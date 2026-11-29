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
		//Particion, se comprimen y quedan uno al lado del otro dos bloques con valor igual 2
		List<Block> compress5 = merger.getCompress(line(0,2,0,2));
		assertEquals(2, compress5.size());
		assertEquals(2, compress5.get(0).getValue());
		assertEquals(2, compress5.get(1).getValue());
		
		
		//Particion, se comprimen y quedan uno al lado del otro dos bloques con valor igual 4 y un blque valor 2 al final
		List<Block> compress6 = merger.getCompress(line(0,4,4,2));
		assertEquals(3, compress6.size());
		assertEquals(4, compress6.get(0).getValue());
		assertEquals(4, compress6.get(1).getValue());
		assertEquals(2, compress6.get(2).getValue());
		
		
		//Particion, se comprimen y quedan uno al lado del otro dos bloques con valor igual 2
		List<Block> compress7 = merger.getCompress(line(2,0,0,2));
		assertEquals(2, compress7.size());
		assertEquals(2, compress7.get(0).getValue());
		assertEquals(2, compress7.get(1).getValue());
		
		List<Block> compress8 = merger.getCompress(null);             //Caso limite, se pasa null como parametro
		assertEquals(0, compress8.size());
	}
	
	//decision i condition coverage de mergeLine:
		//D1: if(A && B), A = i+1 < size (hi ha següent), B = canMergeWith(següent)
			//true:  r5 (0,2,0,2) → A=T, B=T (es fusionen els 2)
			//false: r4 (2,4,2,8) → A=T, B=F (2 i 4 no es fusionen)
			//false: r2 (0,0,0,2) → A=F (només hi ha un bloc, B no s'avalua)
		//D2: while(merged.size() < line.length)
			//true:  r2 (cal omplir amb 0s)      false: r4 (la línia ja té 4 blocs)
	@Test
	void testMergeLine()
	{
		//Casos 1 - No hay nada que mergear
		MergeResult r = merger.mergeLine(line(0,0,0,0));    //Caso limite, no mergea, no cambia, solo 0s
		assertEquals(0,r.points());
		assertFalse(r.changed());
		assertArrayEquals(line(0,0,0,0), r.line());
		
		
		MergeResult r2 = merger.mergeLine(line(0,0,0,2));   //Particion, no mergea pero si que cambia, el 2 a la izquierda
		assertEquals(0,r2.points());
		assertTrue(r2.changed());
		assertArrayEquals(line(2,0,0,0), r2.line());

		
		MergeResult r3 = merger.mergeLine(line(0,4,0,2));   //Particion, no mergea pero si que cambia, el 4 y 2 a la izquierda
		assertEquals(0,r3.points());
		assertTrue(r3.changed());
		assertArrayEquals(line(4,2,0,0), r3.line());


		
		MergeResult r4 = merger.mergeLine(line(2,4,2,8));   //Caso limite, no se puede mover, ni mergea ni cambia
		assertEquals(0,r4.points());
		assertFalse(r4.changed());
		assertArrayEquals(line(2,4,2,8), r4.line());

		
		//Casos 2 - Se puede mergear
		MergeResult r5 = merger.mergeLine(line(0,2,0,2));    //Particion, se mergean los 2s y se dejan a la punta izquierda mas tres 0s al final
		assertEquals(4,r5.points());
		assertTrue(r5.changed());
		assertArrayEquals(line(4,0,0,0), r5.line());

		
		
		//Particion, se mergean los 4s del medio y se crea un nuevo bloque de valor 8 a la izquierda del todo
		//y a su lado se desplazo el valor 2, se crean tambien dos 0s al final
		MergeResult r6 = merger.mergeLine(line(0,4,4,2));
		assertEquals(8,r6.points());
		assertTrue(r6.changed());
		assertArrayEquals(line(8,2,0,0), r6.line());


		//Particion, se mergean los 2s de las puntas y se crea un nuevo bloque de valor 4 a la izquierda del todo + tres 0s al final de la linea
		MergeResult r7 = merger.mergeLine(line(2,0,0,2));
		assertEquals(4,r7.points());
		assertTrue(r7.changed());
		assertArrayEquals(line(4,0,0,0), r7.line());


		MergeResult r8 = merger.mergeLine(line(2,4,2,2));   //Caso limite, se mergean los 2s, puntuacio = 4 y se crea un nuevo 0 al final
		assertEquals(4,r8.points());
		assertTrue(r8.changed());
		assertArrayEquals(line(2,4,4,0), r8.line());
		
		
		MergeResult r9 = merger.mergeLine(line(2,2,2,2));    // Caso límite: doble fusión
		assertEquals(8, r9.points());
		assertTrue(r9.changed());
		assertArrayEquals(line(4,4,0,0), r9.line());

		
		MergeResult r10 = merger.mergeLine(line(2,2,2,0));   // Caso límite: número impar, se fusiona la pareja de la izquierda
		assertEquals(4, r10.points());
		assertTrue(r10.changed());
		assertArrayEquals(line(4,2,0,0), r10.line());

		
		MergeResult r11 = merger.mergeLine(line(4,4,8,0));   // Caso límite: no se fusiona en cadena (el 8 nuevo con el 8 existente)
		assertEquals(8, r11.points());
		assertTrue(r11.changed());
		assertArrayEquals(line(8,8,0,0), r11.line());
	}

	@Test
	void testLoopMergeLine() {
		//Loop testing del for de mergeLine: da una vuelta por cada bloque de la línea comprimida (máximo 4)
		MergeResult r0 = merger.mergeLine(line(0,0,0,0));      //0 vueltas: línea vacía
		assertArrayEquals(line(0,0,0,0), r0.line());
		assertFalse(r0.changed());

		MergeResult r1 = merger.mergeLine(line(0,0,0,4));      //1 vuelta: un solo bloque
		assertArrayEquals(line(4,0,0,0), r1.line());
		assertTrue(r1.changed());

		MergeResult r2 = merger.mergeLine(line(2,4,0,0));      //2 vueltas: dos bloques distintos
		assertArrayEquals(line(2,4,0,0), r2.line());
		assertFalse(r2.changed());

		MergeResult r3 = merger.mergeLine(line(2,4,8,0));      //máximo - 1: 3 vueltas
		assertArrayEquals(line(2,4,8,0), r3.line());
		assertFalse(r3.changed());

		MergeResult r4 = merger.mergeLine(line(2,4,8,16));     //máximo: 4 vueltas, línea llena sin fusiones
		assertArrayEquals(line(2,4,8,16), r4.line());
		assertFalse(r4.changed());
		assertEquals(0, r4.points());

		MergeResult rSalto = merger.mergeLine(line(2,2,4,4));  //4 bloques pero solo 2 vueltas: cada fusión salta (i++)
		assertArrayEquals(line(4,8,0,0), rSalto.line());
		assertEquals(12, rSalto.points());
	}
}
