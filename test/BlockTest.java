import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class BlockTest {

	private boolean jumpAssertConstructor(int value) {
		try
		{
			Block b = new Block(value);
			return false;
		}
		catch(AssertionError e)
		{
			return true;
		}
	}
	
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
		
		assertFalse(jumpAssertConstructor(2048));   //Valor frontera, value objetivo del juego
		
		
		//Casos invalidos
		assertTrue(jumpAssertConstructor(-1));   //Valor frontera, value justo por debajo del 0 y negativo
		assertTrue(jumpAssertConstructor(1));    //Valor frontera, value justo por encima de 0
		assertTrue(jumpAssertConstructor(6));    //Valor intermedio, par pero invalido(no es potencia de 2)
		assertTrue(jumpAssertConstructor(2047));   //Valor frontera, value justo abajo del objetivo
		assertFalse(jumpAssertConstructor(2048));    //Valor frontera, value justo arriba del objetivo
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
	
	//decision i condition coverage de canMergeWith:
		//D1: if (other == null)                               --> true: b1.canMergeWith(null)            false: resta de casos
		//D2: if (A && B),         A = mateix valor, B = valor != 0    --> true: b1/b2 (2,2)              false: b1/b3 (2,4)
		//Condicions de D2: A=T, B=T: b1/b2 (2,2) | A=F: b1/b3 (2,4) (B no s'avalua) | A=T,B=F: b4/b5 (0,0)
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
		assertEquals(false, b1.canMergeWith(null)); //Entrada invalida

	}
	
	@Test
	void testEquals()
	{
		//Comprobamos si 2 bloques son iguales, su value
		Block b1 = new Block(2);
		Block b2 = new Block(2);
		Block b3 = new Block(4);
		Block b4 = new Block(0);
		Block b5 = new Block(0);
		
		
		assertTrue(b1.equals(b2));    //Particion, 2 bloques con el mismo valor son iguales
		assertFalse(b2.equals(b3));   //Particion, 2 bloques con valores no iguales son diferentes
		assertTrue(b4.equals(b5));    //Caso limite, 2 bloques de 0 aunque no se puedan fusionar son iguales
		assertFalse(b1.equals(null)); //Caso limite, 1 bloque con numero y otro que apunta a null no son iguales
		assertFalse(b4.equals(null)); //Caso limite, 1 bloque que apunta a null y otro tiene valor 0 no son iguales
		assertFalse(b1.equals("2"));  //Entrada invalida, objeto no perteneciente a la clase
		assertTrue(b1.equals(b1));    //Particion, el mismo objeto (misma referencia) es igual a si mismo
	}
	
	
	@Test
	void testHashCode()
	{
		Block b1 = new Block(2);
		Block b2 = new Block(2);
		Block b3 = new Block(4);
		
		assertEquals(b1.hashCode(), b2.hashCode());    //Particion, mismos values tendran mismo hash code
		
		boolean b2b3hash = b2.hashCode() == b3.hashCode();
		assertFalse(b2b3hash);   //Particion, diferentes values, diferentes hash codes
	}

	@Test
	void testBlockDataDriven()
	{
		//Data driven: cada valor de la tabla con si es valido o no para el constructor
		int[] valores = {
			-2048,   //Particion invalida: negativo potencia de 2
			-2,      //Particion invalida: negativo par
			-1,      //Valor frontera: justo por debajo de 0
			0,       //Valor frontera: 0 = casilla vacia (valido)
			1,       //Valor frontera: justo por encima de 0, 2^0 no es valido
			2,       //Valor frontera: el primer valor valido
			3,       //Valor frontera: justo por encima de 2, impar
			4,       //Particion valida: potencia de 2
			6,       //Particion invalida: par pero no potencia de 2
			12,      //Particion invalida: multiplo de potencia de 2
			1024,    //Particion valida: potencia de 2 grande
			2047,    //Valor frontera: justo por debajo de 2048
			2048,    //Valor frontera: objetivo del juego
			2049,    //Valor frontera: justo por encima de 2048
			3072,    //Particion invalida: 2048 + 1024, par pero no potencia de 2
			4096     //Particion valida: se puede seguir jugando despues de 2048
		};
		
		boolean[] validos = {
			false, false, false, true, false, true, false, true,
			false, false, true, false, true, false, false, true
		};

		for(int k = 0; k < valores.length; k++)
		{
			assertEquals(!validos[k], jumpAssertConstructor(valores[k]));   //salta la precondicion solo si no es valido
			if(validos[k])
				assertEquals(valores[k], new Block(valores[k]).getValue());  //si es valido, guarda el valor
		}
	}

	@Test
	void testLoopIsPowerOfTwo() {
		//Loop testing del while de isPowerOfTwo: da una vuelta por cada vez que el número se puede dividir entre 2
		assertTrue(jumpAssertConstructor(3));       //0 vueltas: 3 es impar, no entra al while -> no es potencia de 2
		assertFalse(jumpAssertConstructor(2));      //1 vuelta: 2 -> 1
		assertTrue(jumpAssertConstructor(6));       //1 vuelta: 6 -> 3, sale del while pero no es 1 -> inválido
		assertFalse(jumpAssertConstructor(4));      //2 vueltas: 4 -> 2 -> 1
		assertTrue(jumpAssertConstructor(12));      //2 vueltas: 12 -> 6 -> 3 -> inválido
		assertFalse(jumpAssertConstructor(64));     //valor típico: 6 vueltas
		assertFalse(jumpAssertConstructor(1024));   //máximo - 1: 10 vueltas
		assertFalse(jumpAssertConstructor(2048));   //máximo (objetivo del juego): 11 vueltas
	}
}
