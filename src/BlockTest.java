import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class BlockTest {

	@Test
	void testBlock() {
		//Constructor por defecto
		Block b1 = new Block();
		assertEquals(b1.getValue(), 0);
	}

}
