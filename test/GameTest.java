import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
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
	
	@Test
	void testConstructor() {
		//test constructor por defecto
		Game g = new Game();
		assertNotNull(g.getBoard());
		assertEquals(0, g.getScore());
		assertFalse(g.isGameOver());
		assertFalse(g.isGameWon());
		
		
		//test constructor por parametros 
		Board b = new Board();
		RandomGenerator r = new RandomGenerator();
		Game g1 = new Game(50, b, r);
		
		assertSame(b, g1.getBoard());
		assertEquals(50, g1.getScore());
		assertFalse(g1.isGameOver());
		assertFalse(g1.isGameWon());
		
		//Casos invalidos
		assertTrue(jumpAssertConstructor(-1, b, r));
		assertTrue(jumpAssertConstructor(0, b, r));
		assertTrue(jumpAssertConstructor(1, null, r));
		assertTrue(jumpAssertConstructor(1, b, null));
		assertTrue(jumpAssertConstructor(50, null, null));	
	}
	
	@Test
	void testStart() {
		Game g = new Game();
		g.start();
		
		 // Partición: después de start hay exactamente INIT_BLOCKS bloques en el tablero
	    int ocupadas = Board.SIZE * Board.SIZE - g.getBoard().getEmptyCells().size();
	    assertEquals(Game.init_blocks, ocupadas);

	    // Los bloques iniciales solo pueden ser 2 o 4, o 0 si está vacío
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
		
		Game g1 = new Game(0,b1,new MockRandomGenerator(0,14,1));
		
		g1.generateRandomBlock();    //valor frontera inferior, nuevo bloque en la primer casilla
		assertEquals(2, b1.getBlock(0, 0).getValue());
		assertEquals(15, b1.getEmptyCells().size());
		
		
		g1.generateRandomBlock();    //valor frontera superior, nuevo bloque en la ultima casilla
		assertEquals(2,b1.getBlock(3, 3).getValue());   
		assertEquals(14, b1.getEmptyCells().size());
		
		
		g1.generateRandomBlock();    //particion, nuevo bloque en la segunda casilla, se salta el primero que tiene un bloque
		assertEquals(2, b1.getBlock(0, 1).getValue());  
		assertEquals(13, b1.getEmptyCells().size());
		

		int[][] full = {
			    {2, 4, 2, 4},
			    {4, 4, 16, 2},
			    {2, 4, 2, 2},
			    {8, 8, 4, 2}
			};
		Board b2 = new Board(full);
		
		Game g2 = new Game(0, b2, new MockRandomGenerator());
		g2.generateRandomBlock();   //no deberia cambiar nada, el tablero esta lleno
		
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
	}
	
	
	@Test
	void testMove() {
		//Tablero sin cambios, devuelve false y no hay mas puntos que antes
		int[][] noChanges = {
			    {2, 4, 2, 4},
			    {4, 2, 16, 2},
			    {2, 4, 2, 4},
			    {4, 8, 4, 2}
			};
		Board b1 = new Board(noChanges);       
		
		Game g1 = new Game(24, b1, new MockRandomGenerator());
		
		assertFalse(g1.move(Direction.LEFT));
		assertEquals(24,g1.getScore());
		
		
		//Tablero con cambios y se puede mover, comprobamos nuevo puntaje
		int[][] changes = {
			    {2, 2, 2, 4},
			    {2, 4, 16, 4},
			    {16, 32, 2, 4},
			    {4, 8, 4, 2}
			};
		Board b2 = new Board(changes);       
		
		Game g2 = new Game(24, b2, new MockRandomGenerator(0));
		
		assertTrue(g2.move(Direction.LEFT));
		assertEquals(28, g2.getScore());
		
		
		//Tablero lleno de nuevo después del anterior movimiento, devuelve false
		assertTrue(g2.isGameOver());     
		assertFalse(g2.move(Direction.LEFT));    //no puede seguir moviendo, game over
	}
}
