import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class GameTest {

	private boolean jumpAssertConstructor(int score, Board board, RandomGenerator random)
	{
		try
		{
			Game g = new Game(score,board,random);
			return false;
		}catch(AssertionError e)
		{
			return true;
		}
	}

	private boolean jumpAssertMove(Game g, Direction dir) {
	    try {
	        g.move(dir);
	        return false;
	    } catch (AssertionError e) {
	        return true;
	    }
	}

	@Test
	void testConstructor() {
		//test constructor por defecto
		Game g = new Game();
		assertNotNull(g.getBoard());
		assertEquals(0, g.getScore());
		assertFalse(g.isGameOver());
		assertFalse(g.isGameWon());


		//test constructor por parametros (partición válida)
		Board b = new Board();
		RandomGenerator r = new RandomGenerator();
		Game g1 = new Game(50, b, r);

		assertSame(b, g1.getBoard());
		assertEquals(50, g1.getScore());
		assertFalse(g1.isGameOver());
		assertFalse(g1.isGameWon());
		assertFalse(jumpAssertConstructor(0, b, r));		// valor frontera: 0 es el mínimo score válido

		//Casos invalidos
		assertTrue(jumpAssertConstructor(-1, b, r));		// valor frontera: -1 justo por debajo del mínimo
		assertTrue(jumpAssertConstructor(1, null, r));		// partición inválida: board null
		assertTrue(jumpAssertConstructor(1, b, null));		// partición inválida: random null
		assertTrue(jumpAssertConstructor(50, null, null));	// partición inválida: ambos null
	}

	@Test
	void testStart() {
		Game g = new Game();
		g.start();

		 // Partición: después de start hay exactamente init_blocks bloques en el tablero
	    int ocupadas = Board.SIZE * Board.SIZE - g.getBoard().getEmptyCells().size();
	    assertEquals(Game.init_blocks, ocupadas);

	    // Los bloques iniciales solo pueden ser 2, o 0 si la casilla está vacía
	    for (int f = 0; f < Board.SIZE; f++)
	        for (int c = 0; c < Board.SIZE; c++) {
	            int v = g.getBoard().getBlock(f, c).getValue();
	            assertTrue(v == 0 || v == 2);
	        }

	    assertFalse(g.isGameWon());
		assertFalse(g.isGameOver());
		assertEquals(0, g.getScore());
	}

	@Test
	void testGenerateRandomBlock() {
		Board b1 = new Board(new int[][] {
		    {0, 0, 0, 0},
		    {0, 0, 0, 0},
		    {0, 0, 0, 0},
		    {0, 0, 0, 0}
		});

		// El mock devuelve un índice de la lista de casillas vacías (recorrida fila a fila)
		Game g1 = new Game(0,b1,new MockRandomGenerator(0,14,0));

		g1.generateRandomBlock();    //valor frontera inferior: índice 0 → nuevo bloque en la primera casilla (0,0)
		assertEquals(2, b1.getBlock(0, 0).getValue());
		assertEquals(15, b1.getEmptyCells().size());


		g1.generateRandomBlock();    //valor frontera superior: índice 14 (último de 15) → última casilla (3,3)
		assertEquals(2,b1.getBlock(3, 3).getValue());
		assertEquals(14, b1.getEmptyCells().size());


		g1.generateRandomBlock();    //partición: índice 0 otra vez, pero (0,0) ya está ocupada y no está en la lista → cae en (0,1)
		assertEquals(2, b1.getBlock(0, 1).getValue());
		assertEquals(13, b1.getEmptyCells().size());


		// Partición: tablero lleno → no se genera nada (el mock vacío fallaría si se llamara a nextInt)
		int[][] full = {
			    {2, 4, 2, 4},
			    {4, 4, 16, 2},
			    {2, 4, 2, 2},
			    {8, 8, 4, 2}
			};
		Board b2 = new Board(full);

		Game g2 = new Game(0, b2, new MockRandomGenerator());
		g2.generateRandomBlock();

		assertArrayEquals(full, b2.toInts());
		assertEquals(0, b2.getEmptyCells().size());
	}


	@Test
	void testRestart()
	{
		 // Partición: partida con puntos y tablero lleno → vuelve al estado inicial
	    int[][] full = {
	        {2, 4, 2, 4},
	        {4, 2, 4, 2},
	        {2, 4, 2, 4},
	        {4, 2, 4, 2}
	    };
	    Board old = new Board(full);
	    Game g = new Game(50, old, new MockRandomGenerator(0, 0));   // start() hara 2 llamadas

	    g.restart();

	    assertEquals(0, g.getScore());                              // score reiniciado
	    assertNotSame(old, g.getBoard());                           // tablero nuevo
	    assertEquals(14, g.getBoard().getEmptyCells().size());      // solo los 2 bloques iniciales
	    assertEquals(2, g.getBoard().getBlock(0, 0).getValue());   // 1er bloque → 1a vacía
	    assertEquals(2, g.getBoard().getBlock(0, 1).getValue());   // 2o bloque → 1a vacía restante
	    assertFalse(g.isGameOver());
	    assertFalse(g.isGameWon());
	    
	    
	    
	    // Después de un game over, restart vuelve a dejar gameOver y gameWon a false
        int[][] almostFull = {
                    {2, 2, 2, 4},
                    {2, 4, 16, 8},
                    {16, 32, 2, 4},
                    {4, 8, 4, 2}
                };
        
        Game g2 = new Game(24, new Board(almostFull), new MockRandomGenerator(0, 0, 0));  // 1 para move + 2 para start
        g2.move(Direction.LEFT);
        assertTrue(g2.isGameOver());        // comprobamos que de verdad está en game over

        g2.restart();
        assertFalse(g2.isGameOver());
        assertFalse(g2.isGameWon());
        assertEquals(0, g2.getScore());
        assertEquals(14, g2.getBoard().getEmptyCells().size());
	}


	@Test
	void testMove() {
		int[][] t0 = {
			    {2, 4, 2, 4},
			    {4, 2, 16, 2},
			    {2, 4, 2, 4},
			    {4, 8, 4, 2}
			};
		Board b0 = new Board(t0);

		Game g0 = new Game(24, b0, new MockRandomGenerator());

		assertTrue(jumpAssertMove(g0, null));    		// partición inválida: dirección null (precondición)
		assertFalse(jumpAssertMove(g0, Direction.LEFT));	// partición válida: una dirección válida no salta


		// Partición: tablero sin cambios → devuelve false, no suma puntos y no genera bloque
		// (el mock está vacío: si se generara un bloque, el test fallaría)
		assertFalse(g0.move(Direction.LEFT));
		assertEquals(24, g0.getScore());
		assertArrayEquals(t0, b0.toInts());


		// Partición: tablero con cambios y fusión → suma puntos y genera un bloque nuevo
		int[][] changes = {
			    {2, 2, 2, 4},
			    {2, 4, 16, 8},
			    {16, 32, 2, 4},
			    {4, 8, 4, 2}
			};
		Board b2 = new Board(changes);

		Game g2 = new Game(24, b2, new MockRandomGenerator(0));	// única vacía tras mover: (0,3)

		assertTrue(g2.move(Direction.LEFT));
		assertEquals(28, g2.getScore());						// 24 + 4 de la fusión 2+2
		assertEquals(2, b2.getBlock(0, 3).getValue());			// bloque nuevo generado


		// Partición: tras el movimiento el tablero queda lleno y sin movimientos → game over
		assertTrue(g2.isGameOver());
		assertFalse(g2.isGameWon());

		// Caja blanca: con gameOver = true, move devuelve false sin hacer nada
		assertFalse(g2.move(Direction.RIGHT));
		assertEquals(28, g2.getScore());


		// Valor frontera: se llega exactamente a 2048 → victoria
		int[][] winCond = {
			    {2, 64, 2, 4},
			    {2, 4, 16, 4},
			    {16, 32, 2, 4},
			    {1024, 1024, 4, 8}
			};
		Board b3 = new Board(winCond);

		Game g3 = new Game(2000, b3, new MockRandomGenerator(0));	// única vacía tras mover: (3,3)

		assertTrue(g3.move(Direction.LEFT));
		assertEquals(4048, g3.getScore());						// 2000 + 2048
		assertTrue(g3.isGameWon());
		assertFalse(g3.isGameOver());							// aún se puede mover (columna 0: 2,2)


		// Valor frontera: justo por debajo, se llega a 1024 → no hay victoria
		int[][] almostWin = {
			    {512, 512, 0, 0},
			    {0, 0, 0, 0},
			    {0, 0, 0, 0},
			    {0, 0, 0, 0}
			};
		Board b4 = new Board(almostWin);

		Game g4 = new Game(0, b4, new MockRandomGenerator(0));		// primera vacía tras mover: (0,1)

		assertTrue(g4.move(Direction.LEFT));
		assertEquals(1024, g4.getScore());
		assertFalse(g4.isGameWon());
		assertFalse(g4.isGameOver());
	}

	// Path coverage del mètode move de Game: 6 camins possibles
	//   C1: gameOver = true                                   → return false            (testMove: g2 després del game over)
	//   C2: gameOver = false, changed = false                 → return false            (testMove: g0, tauler sense canvis)
	//   C3: changed, no arriba a 2048, encara es pot moure    → return true             (testMove: g4, 512+512)
	//   C4: changed, arriba a 2048, encara es pot moure       → gameWon                 (testMove: g3, 1024+1024)
	//   C5: changed, no arriba a 2048, no es pot moure        → gameOver                (testMove: g2)
	//   C6: changed, arriba a 2048 i no es pot moure          → gameWon i gameOver      (aquest test)
	@Test
	void testMovePathCoverage() {
		// Camí C6: la fusió 1024+1024 fa 2048 i, amb el bloc nou a (3,3), el tauler queda ple sense moviments
		int[][] winAndOver = {
			    {2, 4, 2, 4},
			    {4, 2, 4, 2},
			    {2, 4, 2, 4},
			    {1024, 1024, 8, 16}
			};
		Board b = new Board(winAndOver);
		Game g = new Game(0, b, new MockRandomGenerator(0));		// única casella buida després de moure: (3,3)

		assertTrue(g.move(Direction.LEFT));
		assertEquals(2048, g.getScore());
		int[][] esperat = {
			    {2, 4, 2, 4},
			    {4, 2, 4, 2},
			    {2, 4, 2, 4},
			    {2048, 8, 16, 2}
			};
		assertArrayEquals(esperat, b.toInts());
		assertTrue(g.isGameWon());		// el primer if dins de changed és true
		assertTrue(g.isGameOver());		// el segon if dins de changed també és true
	}
	
	@Test
	void testMoveMockBoard() {
	        MockBoard board;
	        Game game;

	        //Mock: el tablero no cambia → no suma puntos y no sale ningún bloque nuevo
	        board = new MockBoard(false, 0, false, true);
	        game = new Game(0, board, new MockRandomGenerator(0));
	        assertFalse(game.move(Direction.LEFT));
	        assertEquals(1, board.getMoveCalls());                   //Game ha llamado a board.move una vez
	        assertEquals(Direction.LEFT, board.getLastDirection());  //con la dirección correcta
	        assertEquals(0, game.getScore());
	        assertEquals(16, board.getEmptyCells().size());          //no ha generado ningún bloque

	        //Mock: el tablero cambia y gana 8 puntos → el score sube 8 y sale un bloque nuevo
	        board = new MockBoard(true, 8, false, true);
	        game = new Game(0, board, new MockRandomGenerator(0));   //el bloque nuevo irá a (0,0)
	        assertTrue(game.move(Direction.UP));
	        assertEquals(8, game.getScore());
	        assertEquals(2, board.getBlock(0, 0).getValue());        //ha generado el bloque nuevo
	        assertFalse(game.isGameWon());
	        assertFalse(game.isGameOver());

	        //Mock: después de mover, el tablero contiene 2048 → partida ganada
	        board = new MockBoard(true, 2048, true, true);
	        game = new Game(0, board, new MockRandomGenerator(0));
	        game.move(Direction.LEFT);
	        assertTrue(game.isGameWon());

	        //Mock: después de mover, el tablero no se puede mover → game over
	        board = new MockBoard(true, 4, false, false);
	        game = new Game(0, board, new MockRandomGenerator(0));
	        game.move(Direction.LEFT);
	        assertTrue(game.isGameOver());

	        //Mock: con la partida acabada, move no llega ni a llamar a board.move
	        assertFalse(game.move(Direction.LEFT));
	        assertEquals(1, board.getMoveCalls());                   //sigue siendo 1: la segunda vez no lo ha llamado
	}
}
