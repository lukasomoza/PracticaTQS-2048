import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.List;

class LineMergerTest {

	private Block[] line(int a, int b, int c, int d)  //Creamos este metodo para generar la linea, devuelve un array de blocks 
	{
	    Block[] result = { new Block(a), new Block(b), new Block(c), new Block(d) };
	    return result;
	}
	
	private LineMerger merger = new LineMerger();
	
	
	@Test
	void testCompress() {
		//Casos 1 - no se juntan valores iguales
		List<Block> compress1 = merger.getCompress(line(0,0,0,0));    //Caso limite, no se puede comprimir nada, hay solo 0s
		assertEquals(0, compress1.size());
		 
		
		List<Block> compress2 = merger.getCompress(line(0,0,0,2));    //Particion, se comprime el 2 y es el unico valor de la List
		assertEquals(1, compress2.size());
		assertEquals(2, compress2.get(0).getValue());


		List<Block> compress3 = merger.getCompress(line(0,4,0,2));    //Particion, se comprimen el 4(index 0 List) y el 2(index 1 List)
		assertEquals(2, compress3.size());
		assertEquals(4, compress3.get(0).getValue());
		assertEquals(2, compress3.get(1).getValue());


		List<Block> compress4 = merger.getCompress(line(2,8,4,2));     //Caso limite, no se puede comprimir nada, está la linea llena
		assertEquals(4, compress4.size());
		assertEquals(2, compress4.get(0).getValue());
		assertEquals(8, compress4.get(1).getValue());
		assertEquals(4, compress4.get(2).getValue());
		assertEquals(2, compress4.get(3).getValue());
		
		
		//Casos 2 - se juntan valores iguales
		List<Block> compress5 = merger.getCompress(line(0,2,0,2));    //Particion, se comprimen y quedan uno al lado del otro dos bloques con valor igual 2
		assertEquals(2, compress5.size());
		assertEquals(2, compress5.get(0).getValue());
		assertEquals(2, compress5.get(1).getValue());
		
		
		List<Block> compress6 = merger.getCompress(line(0,4,4,2));    //Particion, se comprimen y quedan uno al lado del otro dos bloques con valor igual 4 y un blque valor 2 al final
		assertEquals(3, compress6.size());
		assertEquals(4, compress6.get(0).getValue());
		assertEquals(4, compress6.get(1).getValue());
		assertEquals(2, compress6.get(2).getValue());
		
		
		List<Block> compress7 = merger.getCompress(line(2,0,0,2));    //Particion, se comprimen y quedan uno al lado del otro dos bloques con valor igual 2
		assertEquals(2, compress7.size());
		assertEquals(2, compress7.get(0).getValue());
		assertEquals(2, compress7.get(1).getValue());
		
		List<Block> compress8 = merger.getCompress(null);             //Caso limite, se pasa null como parametro
		assertEquals(0, compress8.size());
	}
	
	@Test
	void testMergeLine()
	{
		//Casos 1 - No hay nada que mergear
		MergeResult r = merger.mergeLine(line(0,0,0,0));    //Caso limite, no mergea, no cambia, solo 0s
		assertEquals(0,r.points());
		assertFalse(r.changed());
		
		
		MergeResult r2 = merger.mergeLine(line(0,0,0,2));   //Particion, no mergea pero si que cambia, el 2 a la izquierda
		assertEquals(0,r2.points());
		assertTrue(r2.changed());

		
		MergeResult r3 = merger.mergeLine(line(0,4,0,2));   //Particion, no mergea pero si que cambia, el 4 y 2 a la izquierda
		assertEquals(0,r3.points());
		assertTrue(r3.changed());

		
		MergeResult r4 = merger.mergeLine(line(2,4,2,8));   //Caso limite, no se puede mover, ni mergea ni cambia
		assertEquals(0,r4.points());
		assertFalse(r4.changed());
		
		//Casos 2 - Se puede mergear
		MergeResult r5 = merger.mergeLine(line(0,2,0,2));    //Particion, se mergean los 2s y se dejan a la punta izquierda
		assertEquals(4,r5.points());
		assertTrue(r5.changed());
		
		
		MergeResult r6 = merger.mergeLine(line(0,4,4,2));   //Particion, se mergean los 4s del medio y se crea un nuevo bloque de valor 8 a la izquierda del todo y a su lado se desplazo el valor 2
		assertEquals(8,r6.points());
		assertTrue(r6.changed());

		
		MergeResult r7 = merger.mergeLine(line(2,0,0,2));   //Particion, se mergean los 2s de las puntas y se crea un nuevo bloque de valor 4 a la izquierda del todo
		assertEquals(4,r7.points());
		assertTrue(r7.changed());

		
		MergeResult r8 = merger.mergeLine(line(2,4,2,2));   //Caso limite, se mergean los 2s, puntuacio = 4 y se crea un nuevo 0 al final
		assertEquals(4,r8.points());
		assertTrue(r8.changed());
	}

}
