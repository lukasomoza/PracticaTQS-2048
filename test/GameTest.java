import static org.junit.Assert.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class GameTest {

	private RandomGenerator random;
	
	@BeforeEach
	void setUp()
	{
		random = new MockRandomGenerator();
	}
	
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
	            assertTrue(v == 0 || v == 2 || v == 4);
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
		
		Game g1 = new Game(0,b1,random);
		
		g1.generateRandomBlock();    //valor frontera inferior, nuevo bloque en la primer casilla
		assertEquals(2, b1.getBlock(0, 0));  
		
		
		g1.generateRandomBlock();    //valor frontera superior, nuevo bloque en la ultima casilla
		assertEquals(2,b1.getBlock(3, 3));     
		
		
		g1.generateRandomBlock();    //particion, nuevo bloque en la segunda casilla, se salta el primero que está vacio
		assertEquals(2, b1.getBlock(0, 1));   
		
		
		
		Board b2 = new Board(new int[][] {
		    {2, 4, 2, 4},    
		    {4, 4, 16, 2},
		    {2, 4, 2, 2},
		    {8, 8, 4, 2}
		});
		
		Game g2 = new Game(0,b2,random);
		g2.generateRandomBlock();   //no deberia cambiar nada, el tablero esta lleno
		
		assertEquals(g2.getBoard(), b2.toInts());
	}

}
