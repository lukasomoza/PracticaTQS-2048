import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class GameTest {

	@Test
	void testConstructor() {
		//test constructor por defecto
		Game g = new Game();
		assertEquals(null, g.getBoard());
		assertEquals(0, g.getScore());
		assertEquals(false, g.isGameOver());
		assertEquals(false, g.isGameWon());

		
	}

}
