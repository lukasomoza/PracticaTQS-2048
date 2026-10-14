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
	
	@Test
	void testBoard() {
		Board board = new Board();
		
		//testeamos algunos casos para ver que se crea todo bien.
		assertTrue(board.getBlock(0, 0).isEmpty());
		assertNotNull(board.getBlock(0, 0));
		assertTrue(board.getBlock(1, 2).isEmpty());
		assertNotNull(board.getBlock(1, 2));
		assertTrue(board.getBlock(0, 3).isEmpty());
		assertNotNull(board.getBlock(0, 3));
		assertTrue(board.getBlock(3, 3).isEmpty());
		assertNotNull(board.getBlock(3, 3));
		
	}

}
