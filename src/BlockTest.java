import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class BlockTest {

	@Test
	void testBlock() {
		//Constructor por defecto
		Block b1 = new Block();
		assertEquals(b1.getValue(), 0);
		
		
		//Constructor con parámetros
		Block b2 = new Block(2);
		assertEquals(b2.getValue(), 2);
		
		Block b3 = new Block(0);
		assertEquals(b3.getValue(), 0);
		
		//No hay que testear mas casos, el invariant los cubre
	}

}
