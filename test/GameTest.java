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

}
