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
		//Casos 1 - no hay nada que comprimir
		List<Block> compress1 = merger.getCompress(line(0,0,0,0));    //Caso limite, no se puede comprimir nada, hay solo 0s
		assertEquals(0, compress1.size());
		 
		List<Block> compress2 = merger.getCompress(line(0,0,0,2));    //Particion, se comprime el 2 y es el unico valor de la List
		assertEquals(1, compress2.size());
		assertEquals(2, compress2.get(0).getValue());


		List<Block> compress3 = merger.getCompress(line(0,4,0,2));    //Particion, se comprimen el 4(index 0 List) y el 2(index 1 List)
		assertEquals(2, compress3.size());
		assertEquals(4, compress3.get(0).getValue());
		assertEquals(2, compress3.get(1).getValue());



		List<Block> compress4 = merger.getCompress(line(2,8,4,2));     //Caso limite, no se puede comprimri nada, está la linea llena
		assertEquals(4, compress4.size());
		assertEquals(2, compress3.get(0).getValue());
		assertEquals(8, compress3.get(1).getValue());
		assertEquals(4, compress3.get(2).getValue());
		assertEquals(2, compress3.get(3).getValue());


	}

}
