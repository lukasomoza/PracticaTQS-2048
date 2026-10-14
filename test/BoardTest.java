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
	
	@Test
	void testsetBlock() {
		Board board = new Board();  // cramos el tablero
		Block b1 = new Block(2);
		Block b2 = new Block(4);
		Block b3 = new Block(8);
		Block b4 = new Block(16);
		
		board.setBlock(0, 0, b1);
		assertEquals(2,board.getBlock(0, 0).getValue() );  // miramos si el valor que hemos insertado sea el correcto en la posicion correcta.
		
		board.setBlock(0, 3, b2);
		assertEquals(4,board.getBlock(0, 3).getValue() );
		
		board.setBlock(3, 3, b3);
		assertEquals(8,board.getBlock(3, 3).getValue() );
		
		board.setBlock(1, 2, b4);
		assertEquals(16,board.getBlock(1, 2).getValue() );  //Particion valida: casilla del medio
		
		board.setBlock(1, 2, b3);
		assertEquals(8,board.getBlock(1, 2).getValue() );   //Sobrescribir una casilla ocupada
	}

}
