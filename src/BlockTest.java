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
	
	@Test 
	void testIsEmpty()
	{
		//Comprobamos si el numero del bloque es 0, representación de vacío en el tablero
		Block b1 = new Block(0);
		assertEquals(true, b1.isEmpty());   //block vacio return true
		
		Block b2 = new Block(2);
		assertEquals(false, b2.isEmpty());  //block con numero != 0, no esta vacio
	}
	
	@Test 
	void testCanMergeWith()
	{
		//Comprobamos si 2 bloques se pueden unir o no
		Block b1 = new Block(2);
		Block b2 = new Block(2);
		Block b3 = new Block(4);
		Block b4 = new Block(0);
		Block b5 = new Block(0);
		
		assertEquals(true, b1.canMergeWith(b2));  //caso de merge, values iguales
		assertEquals(false, b1.canMergeWith(b3)); //caso de no merge, values diferentes
		assertEquals(false, b4.canMergeWith(b5)); //2 bloques vacios no se juntan
		assertEquals(false, b4.canMergeWith(b3)); //bloque vacio y bloque con numero no se juntan
		assertEquals(false, b3.canMergeWith(b4)); //al reves tampoco
		assertEquals(false, b1.canMergeWith(null)); //entrada invalida

	}

}
