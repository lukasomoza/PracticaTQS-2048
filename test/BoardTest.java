import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class BoardTest {

	@Test
	void testgetBlock() {
		Board board = new Board(); //creamos un tablero
		
		//Testeamos esquina izquierda y derecha, arriba y abajo.
		assertTrue(board.getBlock(0, 0).isEmpty()); 
		assertTrue(board.getBlock(0, 3).isEmpty());
		assertTrue(board.getBlock(3, 0).isEmpty());
		assertTrue(board.getBlock(3, 3).isEmpty());
	}

}
