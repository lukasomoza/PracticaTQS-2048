import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class GameTest {

	private boolean jumpAssertConstructor(int score, Board board, RandomGenerator random)
	{
		try
		{
			Game g = new Game(score,board,random);
			return false;	
		}catch(Exception e)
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

}
