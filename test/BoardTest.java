import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.List;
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
	
	//creamos esta funcion para no tener que repetir codigo en cada try/catch
	private boolean jumpAssertSetBlock(Board board,int fila, int columna, Block b)
	{
		try {
			board.setBlock(fila, columna,b);   //intenta llamar a setBlock con esa fila y columna
			return false;                    //si llega aquí, NO ha saltado ningún error → devuelve false
		} catch (AssertionError e) {
			return true;                     //si ha saltado el assert, viene aquí → devuelve true
		}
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
		
		//Mirar si salta la precondición de que los elements no sean negativos, probamos con fila -1
		assertTrue(jumpAssertSetBlock(board,-1,0,b1));
		assertTrue(jumpAssertSetBlock(board,4,0,b1));      //Valor limit:con fila 4
		assertTrue(jumpAssertSetBlock(board,0,-1,b1));     //Valor limit:columna -1
		assertTrue(jumpAssertSetBlock(board,0,4,b1));      //Valor limit:columna 4
		assertTrue(jumpAssertSetBlock(board,1,0,null));    //Precondición:probamos cuando el bloque es null
	}
	
	private void llenarTablero(Board board) {       //Función que llena el tablero de 2
		for(int i = 0; i < Board.SIZE ; i++) {
			for(int j = 0; j < Board.SIZE; j++) {
				board.setBlock(i, j, new Block(2));
			}
		}
	}

	@Test
	void testIsFull() {
		Board board = new Board();
		assertFalse(board.isFull());    //Partición: Tablero vacío
		
		llenarTablero(board);           //Llenamos el tablero
		assertTrue(board.isFull());     //Particion: Tablero lleno
		
		board.setBlock(3, 3, new Block());
		assertFalse(board.isFull());    //Valor frontera: Falta una casilla y loop testing: 16 iteraciones(casilla vacia en 3,3)
		
		board.setBlock(3, 3, new Block(2));  //volvemos a poner un valor en (3,3)
		board.setBlock(0, 0, new Block());   //Loop testing: 1 iteracion(casilla vacia en 0,0)
		assertFalse(board.isFull());
		
		board.setBlock(0, 0, new Block(2));  //volvemos a poner un valor en (0,0)
		board.setBlock(0, 1, new Block());   //Loop testing: 2 iteraciones(casilla vacia en 0,1)
		assertFalse(board.isFull());
		
		board.setBlock(0, 1, new Block(2));  //volvemos a poner un valor en (0,1)
		board.setBlock(1, 2, new Block());   //Loop testing: 7 iteracion(casilla vacia en 1,2)
		assertFalse(board.isFull());
		
		board.setBlock(1, 2, new Block(2));  //volvemos a poner un valor en (1,2)
		board.setBlock(3, 2, new Block());   //Loop testing: 15 iteracion(casilla vacia en 3,2)
		assertFalse(board.isFull());
	}
	
	private void llenarSinParejas(Board board) {       //Función que llena el tablero pero sin parejas
		for(int i = 0; i < Board.SIZE ; i++) {
			for(int j = 0; j < Board.SIZE; j++) {
				if((i+j)%2 == 0)
					board.setBlock(i, j, new Block(2));
				else
					board.setBlock(i, j, new Block(4));
			}
		}
	}
	//decision i condition coverage de canMove:
		//D: if(A || (B && C) || (D && E))
		//A = casella buida, B = i+1 < SIZE, C = es fusiona amb la de sota, D = j+1 < SIZE, E = es fusiona amb la de la dreta
		//decisió true: tauler buit (A=T) | decisió false: tauler ple sense parelles (totes les caselles donen false)
		//A=T: tauler buit                    A=F: tauler ple sense parelles
		//B=T: files 0-2                      B=F: fila 3 (tauler ple sense parelles)
		//C=T: parella vertical (0,0)-(1,0)   C=F: tauler ple sense parelles
		//D=T: columnes 0-2                   D=F: columna 3 (tauler ple sense parelles)
		//E=T: parella horitzontal (0,0)-(0,1) i (3,2)-(3,3)      E=F: tauler ple sense parelles
	@Test
	void testCanMove() {
		Board board = new Board();
		assertTrue(board.canMove());      //Partición: Tablero vacio

		llenarSinParejas(board);          //Llenamos el tablero sin parejas
		assertFalse(board.canMove());     //Partición: Tablero lleno sin parejas(Game Over)

		board.setBlock(0, 0, new Block(8));
		board.setBlock(0, 1, new Block(8)); //creamos una pareja
		assertTrue(board.canMove());      //Partición: Tablero lleno con pareja horizontal

		llenarSinParejas(board);
		board.setBlock(0, 0, new Block(8));
		board.setBlock(1,0, new Block(8));
		assertTrue(board.canMove());      //Partición: Tablero lleno con pareja vertical

		llenarSinParejas(board);
		board.setBlock(1, 2, new Block());    //vaciamos una sola casilla
		assertTrue(board.canMove());          //Valor frontera: lleno sin parejas salvo una casilla vacía

		llenarSinParejas(board);
		board.setBlock(3, 3, new Block());    //vaciamos solo la última casilla
		assertTrue(board.canMove());          //Valor límit: casilla vacía en la última posición (3,3)

		llenarSinParejas(board);
		board.setBlock(3, 2, new Block(8));
		board.setBlock(3, 3, new Block(8));   //pareja en la última fila
		assertTrue(board.canMove());          //Valor límit: pareja horizontal en el borde inferior

		llenarSinParejas(board);
		board.setBlock(2, 3, new Block(8));
		board.setBlock(3, 3, new Block(8));   //pareja en la última columna
		assertTrue(board.canMove());          //Valor límit: pareja vertical en el borde derecho     

	}
	
	@Test
	void testGetEmptyCells(){
		Board board =  new Board();
		
		assertEquals(16,board.getEmptyCells().size());   //Partición: Si el tablero esta vacio
		
		llenarTablero(board);
		assertEquals(0,board.getEmptyCells().size());    //Partición: si el tablero esta lleno
		
		board.setBlock(1, 2, new Block());
		assertEquals(1, board.getEmptyCells().size());
		assertArrayEquals(new int[]{1,2}, board.getEmptyCells().get(0)); //Valor limite: Si una posicion esta vacia.	
		
		llenarTablero(board);
		board.setBlock(2, 1, new Block());              //Vaciamos un bloque de la mitad
		board.setBlock(0, 0, new Block());              //Vaciamos el primer bloque
		board.setBlock(3, 3, new Block());              //Vaciamos el ultimo bloque
		assertEquals(3,board.getEmptyCells().size());
		assertArrayEquals(new int[] {0,0},board.getEmptyCells().get(0));
		assertArrayEquals(new int[] {2,1},board.getEmptyCells().get(1));
		assertArrayEquals(new int[] {3,3},board.getEmptyCells().get(2));  //Partición: Tablero llenos menos tres posiciones, primera, mitad y ultima.
	}
	
	//Devuelve true si cada casilla del tablero tiene el mismo valor que la matriz
    private boolean sameBoard(int[][] matriz, Board board) {
            for(int i = 0; i < Board.SIZE; i++) {
                    for(int j = 0; j < Board.SIZE; j++) {
                            if(board.getBlock(i, j).getValue() != matriz[i][j])
                                    return false;
                    }
            }
            return true;
    }
	
	private boolean assertjumpBoard(int[][] otherBoardInts) {
		try {
			new Board(otherBoardInts);   //pruebas el constructor
			return false;            //Si llega hasat aqui false
		}catch(AssertionError e) {   // si caza el error
		return true;                 //returna true;
		}
	}
    
    @Test
    void testBoardOthers() {

    	int[][] ceros = { {0,0,0,0},
    			{0,0,0,0},
    			{0,0,0,0},
    			{0,0,0,0} };
    	assertTrue(sameBoard(ceros, new Board(ceros)));       //Partición: matriz todo ceros (tablero vacío)

    	int[][] lleno = { {2,4,2,4},
    			{4,2,4,2},
    			{2,4,2,4},
    			{4,2,4,2} };
    	assertTrue(sameBoard(lleno, new Board(lleno)));       //Partición: matriz sin ceros (tablero lleno)

    	int[][] mezcla = { {2,   0, 4,  0},
    			{0,   8, 0, 16},
    			{32,  0, 0,  0},
    			{0, 128, 0, 64} };
    	assertTrue(sameBoard(mezcla, new Board(mezcla)));     //Partición: mezcla de ceros y valores (no simétrica)

    	int[][] unValor = { {0,0,0,0},
    			{0,0,0,0},
    			{0,0,0,0},
    			{0,0,0,2} };
    	assertTrue(sameBoard(unValor, new Board(unValor)));   //Valor frontera: un solo valor (2, el mínimo) en la última casilla

    	int[][] unCero = { {0,4,2,4},
    			{4,2,4,2},
    			{2,4,2,4},
    			{4,2,4,2048} };
    	assertTrue(sameBoard(unCero, new Board(unCero)));     //Valor frontera: un solo cero en la primera casilla y 2048 en la última
    	
    	int[][] tresXcuatro = { {0,0,0,0},
    			{0,0,0,0},
    			{0,0,0,0}};
    	assertTrue(assertjumpBoard(tresXcuatro));             //Precondición: Valor filas incorrecto
    	
    	int[][] cuatroXtres = { {0,0,0},
    			{0,0,0},
    			{0,0,0},
    			{0,0,0}};
    	assertTrue(assertjumpBoard(cuatroXtres));             //Precondición: Valor columnas incorrecto
    	
    	int[][] cincoXcuatro = { {0,0,0,0},
    			{0,0,0,0},
    			{0,0,0,0},
    			{0,0,0,0},
    			{0,0,0,0}};
    	assertTrue(assertjumpBoard(cincoXcuatro));             //Precondición: matriz 5X4
    	
    	int[][] cuatroXcinco = { {0,0,0,0,0},
    			{0,0,0,0,0},
    			{0,0,0,0,0},
    			{0,0,0,0,0}};
    	assertTrue(assertjumpBoard(cuatroXcinco));             //Precondición: matriz 4X5
    	
    	int[][] error = null;
    	assertTrue(assertjumpBoard(error));                    //Precondición: tablero null
    	
    	int[][] filaNull = { {0,0,0,0},
    			null,
    			{0,0,0,0},
    			{0,0,0,0} };
    	assertTrue(assertjumpBoard(filaNull));                //Precondición: fila null
    	
    	int[][] invalidos = { {2,4,-1,0},
    			{8,0,3,0},
    			{0,0,0,0},
    			{0,1,0,0} };
    	assertTrue(assertjumpBoard(invalidos));               //Precondición: matriz con valores invalidos
    	
    }

    @Test
    void testToInts() {
    	
    	int[][] ceros = { {0,0,0,0},
    			{0,0,0,0},
    			{0,0,0,0},
    			{0,0,0,0} };
    	assertArrayEquals(ceros, new Board(ceros).toInts());  //Partición: matriz todo ceros (tablero vacío)
    	
    	int[][] lleno = { {2,4,2,4},
    			{4,2,4,2},
    			{2,4,2,4},
    			{4,2,4,2} };
    	assertArrayEquals(lleno, new Board(lleno).toInts());  //Partición: matriz sin ceros (tablero lleno)
    	
    	int[][] mezcla = { {2,   0, 4,  0},
    			{0,   8, 0, 16},
    			{32,  0, 0,  0},
    			{0, 128, 0, 64} };
    	assertArrayEquals(mezcla, new Board(mezcla).toInts());  //Partición: mezcla de ceros y valores (no simétrica)
    	
    	int[][] unValor = { {0,0,0,0},
    			{0,0,0,0},
    			{0,0,0,0},
    			{0,0,0,2} };
    	assertArrayEquals(unValor, new Board(unValor).toInts()); //Valor frontera: un solo valor (2, el mínimo) en la última casilla
    	
    	int[][] unCero = { {0,4,2,4},
    			{4,2,4,2},
    			{2,4,2,4},
    			{4,2,4,2048} };
    	assertArrayEquals(unCero, new Board(unCero).toInts());  //Valor frontera: un solo cero en la primera casilla y 2048 en la última
    	
    	Board board = new Board();
    	int[][] m = board.toInts();
    	m[0][0] = 2;
    	assertEquals(0,board.getBlock(0, 0).getValue() );       //Independencia: modificar la matriz devuelta no cambia el tablero.
    }
    
    @Test
    void testContains() {
    	Board board =  new Board();
    	
    	assertFalse(board.contains(2));        //Partición: Buscamos un valor en un board vacio
    	
    	board.setBlock(1, 2, new Block(32));   //Añadimos un valor al Board
    	assertFalse(board.contains(2));        //Partición: Buscamos un valor que no se encontrara y Loop testing: 16 iteraciones sin encontrarlo.
    	assertTrue(board.contains(32));        //Partición: Buscamos un valor que se encontrara.
    	
    	board.setBlock(1, 3, new Block(32));
    	assertTrue(board.contains(32));        //Partición: Buscamos un valor que se encontrara aunque haya varios.
    	
    	board.setBlock(2, 1, new Block(2));
    	assertTrue(board.contains(2));         //Valor frontera: Buscamos un valor que se encontrara(2)
    	
    	board.setBlock(2, 2, new Block(2048));
    	assertTrue(board.contains(2048));      //Valor frontera: Buscamos un valor que se encontrara y sera el final del juego(2048)
    	
    	board.setBlock(0, 0, new Block(2));
    	assertTrue(board.contains(2));         //Loop testing: 1 iteración
    	
    	board.setBlock(0, 1, new Block(8));    
    	assertTrue(board.contains(8));         //Loop testing: 2 iteraciones
    	
    	board.setBlock(0, 1, new Block(2));
    	board.setBlock(1, 1, new Block(8));    
    	assertTrue(board.contains(8));         //Loop testing: 6 iteraciones
    	
    	board.setBlock(1, 1, new Block(2));
    	board.setBlock(3, 2, new Block(8));    
    	assertTrue(board.contains(8));         //Loop testing: 15 iteraciones
    	
    	board.setBlock(3, 2, new Block(2));
    	board.setBlock(3, 3, new Block(8));    
    	assertTrue(board.contains(8));         //Loop testing: 16 iteraciones
    	
    }
    private int[] lineToInts(Block[] line) {
    	int[] values = new int[line.length];
    	for(int i = 0; i < line.length;i++) {
    		values[i] = line[i].getValue();
    	}
    	return values;			
    }
    private boolean jumpAssertGetLine(Board board, int i, Direction dir) {
        try {
            board.getLine(i, dir);      //probamos getLine
            return false;               //si llega aquí, no ha saltado la precondición
        } catch (AssertionError e) {    //si caza el error
            return true;                //ha saltado la precondición
        }
    }
    
    @Test
    void testGetLine() {
    
    	int[][] valores = {{2,    4,     8,     16},
                {32,   64,    128,   256},
                {512,  1024,  2048,  4096},
                {8192, 16384, 32768, 65536} };
                
    	Board board =  new Board(valores);
    	
    	//LEFT: fila tal cual
    	assertArrayEquals(new int[]{2,4,8,16}, lineToInts(board.getLine(0, Direction.LEFT)));                //Valor frontera: fila 0, LEFT
    	assertArrayEquals(new int[]{32,64,128,256}, lineToInts(board.getLine(1, Direction.LEFT)));           //Partición: fila interior 1, LEFT
    	assertArrayEquals(new int[]{8192,16384,32768,65536}, lineToInts(board.getLine(3, Direction.LEFT)));  //Valor frontera: fila 3, LEFT

    	//RIGHT: fila al revés
    	assertArrayEquals(new int[]{16,8,4,2}, lineToInts(board.getLine(0, Direction.RIGHT)));               //Valor frontera: fila 0, RIGHT
    	assertArrayEquals(new int[]{256,128,64,32}, lineToInts(board.getLine(1, Direction.RIGHT)));          //Partición: fila interior 1, RIGHT
    	assertArrayEquals(new int[]{65536,32768,16384,8192}, lineToInts(board.getLine(3, Direction.RIGHT))); //Valor frontera: fila 3, RIGHT

    	//UP: columna de arriba a abajo
    	assertArrayEquals(new int[]{2,32,512,8192}, lineToInts(board.getLine(0, Direction.UP)));             //Valor frontera: columna 0, UP
    	assertArrayEquals(new int[]{4,64,1024,16384}, lineToInts(board.getLine(1, Direction.UP)));           //Partición: columna interior 1, UP
    	assertArrayEquals(new int[]{16,256,4096,65536}, lineToInts(board.getLine(3, Direction.UP)));         //Valor frontera: columna 3, UP

    	//DOWN: columna de abajo a arriba
    	assertArrayEquals(new int[]{8192,512,32,2}, lineToInts(board.getLine(0, Direction.DOWN)));           //Valor frontera: columna 0, DOWN
    	assertArrayEquals(new int[]{16384,1024,64,4}, lineToInts(board.getLine(1, Direction.DOWN)));         //Partición: columna interior 1, DOWN
    	assertArrayEquals(new int[]{65536,4096,256,16}, lineToInts(board.getLine(3, Direction.DOWN)));       //Valor frontera: columna 3, DOWN
    	
    	assertTrue(jumpAssertGetLine(board, -1, Direction.LEFT));   //Precondición: valor frontera i = -1
    	assertTrue(jumpAssertGetLine(board, 4, Direction.LEFT));    //Precondición: valor frontera i = SIZE
    	assertTrue(jumpAssertGetLine(board, 0, null));              //Precondición: dirección null
    	
    	
    }
    
    @Test
    void testSetLine() {
    	 //LEFT: la línea queda tal cual en la fila i
         Board board = new Board();
        
        board.setLine(0, Direction.LEFT, new Block[]{new Block(2), new Block(4), new Block(8), new Block(16)});
        int[][] left0 = { {2,4,8,16}, {0,0,0,0}, {0,0,0,0}, {0,0,0,0} };
        assertArrayEquals(left0, board.toInts());      //Valor frontera: fila 0, LEFT

        board = new Board();
        board.setLine(1, Direction.LEFT, new Block[]{new Block(2), new Block(4), new Block(8), new Block(16)});
        int[][] left1 = { {0,0,0,0}, {2,4,8,16}, {0,0,0,0}, {0,0,0,0} };
        assertArrayEquals(left1, board.toInts());      //Partición: fila interior 1, LEFT

        board = new Board();
        board.setLine(3, Direction.LEFT, new Block[]{new Block(2), new Block(4), new Block(8), new Block(16)});
        int[][] left3 = { {0,0,0,0}, {0,0,0,0}, {0,0,0,0}, {2,4,8,16} };
        assertArrayEquals(left3, board.toInts());      //Valor frontera: fila 3, LEFT

        //RIGHT: la línea queda al revés en la fila i
        board = new Board();
        board.setLine(0, Direction.RIGHT, new Block[]{new Block(2), new Block(4), new Block(8), new Block(16)});
        int[][] right0 = { {16,8,4,2}, {0,0,0,0}, {0,0,0,0}, {0,0,0,0} };
        assertArrayEquals(right0, board.toInts());     //Valor frontera: fila 0, RIGHT

        board = new Board();
        board.setLine(1, Direction.RIGHT, new Block[]{new Block(2), new Block(4), new Block(8), new Block(16)});
        int[][] right1 = { {0,0,0,0}, {16,8,4,2}, {0,0,0,0}, {0,0,0,0} };
        assertArrayEquals(right1, board.toInts());     //Partición: fila interior 1, RIGH

        board = new Board();
        board.setLine(3, Direction.RIGHT, new Block[]{new Block(2), new Block(4), new Block(8), new Block(16)});
        int[][] right3 = { {0,0,0,0}, {0,0,0,0}, {0,0,0,0}, {16,8,4,2} };
        assertArrayEquals(right3, board.toInts());     //Valor frontera: fila 3, RIGHT

        //UP: la línea queda en la columna i de arriba a abajo
        board = new Board();
        board.setLine(0, Direction.UP, new Block[]{new Block(2), new Block(4), new Block(8), new Block(16)});
        int[][] up0 = { {2,0,0,0}, {4,0,0,0}, {8,0,0,0}, {16,0,0,0} };
        assertArrayEquals(up0, board.toInts());        //Valor frontera: columna 0, UP

        board = new Board();
        board.setLine(1, Direction.UP, new Block[]{new Block(2), new Block(4), new Block(8), new Block(16)});
        int[][] up1 = { {0,2,0,0}, {0,4,0,0}, {0,8,0,0}, {0,16,0,0} };
        assertArrayEquals(up1, board.toInts());        //Partición: columna interior 1, U

        board = new Board();
        board.setLine(3, Direction.UP, new Block[]{new Block(2), new Block(4), new Block(8), new Block(16)});
        int[][] up3 = { {0,0,0,2}, {0,0,0,4}, {0,0,0,8}, {0,0,0,16} };
        assertArrayEquals(up3, board.toInts());        //Valor frontera: columna 3, UP

        //DOWN: la línea queda en la columna i de abajo a arriba
        board = new Board();
        board.setLine(0, Direction.DOWN, new Block[]{new Block(2), new Block(4), new Block(8), new Block(16)});
        int[][] down0 = { {16,0,0,0}, {8,0,0,0}, {4,0,0,0}, {2,0,0,0} };
        assertArrayEquals(down0, board.toInts());      //Valor frontera: columna 0, DOWN

        board = new Board();
        board.setLine(1, Direction.DOWN, new Block[]{new Block(2), new Block(4), new Block(8), new Block(16)});
        int[][] down1 = { {0,16,0,0}, {0,8,0,0}, {0,4,0,0}, {0,2,0,0} };
        assertArrayEquals(down1, board.toInts());      //Partición: columna interior 1, D

        board = new Board();
        board.setLine(3, Direction.DOWN, new Block[]{new Block(2), new Block(4), new Block(8), new Block(16)});
        int[][] down3 = { {0,0,0,16}, {0,0,0,8}, {0,0,0,4}, {0,0,0,2} };
        assertArrayEquals(down3, board.toInts());      //Valor frontera: columna 3, DOWN
    	
    	
    }
    
    @Test
    void testMove() {
            Board board;

            //Partición 1: tablero vacío → no se mueve
            int[][] vacio = { {0,0,0,0},
                            {0,0,0,0},
                            {0,0,0,0},
                            {0,0,0,0} };
            board = new Board(vacio);
            assertFalse(board.move(Direction.LEFT));
            assertArrayEquals(vacio, board.toInts());
            assertEquals(0, board.getLastMovePoints());

            //Partición 2: ya colocado y sin fusiones → no se mueve
            int[][] colocado = { {2,4,0,0},
                            {0,0,0,0},
                            {0,0,0,0},
                            {0,0,0,0} };
            board = new Board(colocado);
            assertFalse(board.move(Direction.LEFT));
            assertArrayEquals(colocado, board.toInts());
            assertEquals(0, board.getLastMovePoints());

            //Partición 3: solo desplaza → se mueve sin sumar puntos
            int[][] desplaza = { {0,0,2,4},
                            {0,0,0,0},
                            {0,0,0,0},
                            {0,0,0,0} };
            int[][] desplazaEsperado = { {2,4,0,0},
                            {0,0,0,0},
                            {0,0,0,0},
                            {0,0,0,0} };
            board = new Board(desplaza);
            assertTrue(board.move(Direction.LEFT));
            assertArrayEquals(desplazaEsperado, board.toInts());
            assertEquals(0, board.getLastMovePoints());

            //Partición 4: fusiona → se mueve y suma puntos
            int[][] fusion = { {2,2,0,0},
                            {0,0,0,0},
                            {0,0,0,0},
                            {0,0,0,0} };
            int[][] fusionEsperado = { {4,0,0,0},
                            {0,0,0,0},
                            {0,0,0,0},
                            {0,0,0,0} };
            board = new Board(fusion);
            assertTrue(board.move(Direction.LEFT));
            assertArrayEquals(fusionEsperado, board.toInts());
            assertEquals(4, board.getLastMovePoints());

            //Partición 5: lleno sin movimientos posibles → no se mueve
            int[][] lleno = { {2,4,2,4},
                            {4,2,4,2},
                            {2,4,2,4},
                            {4,2,4,2} };
            board = new Board(lleno);
            assertFalse(board.move(Direction.LEFT));
            assertArrayEquals(lleno, board.toInts());
            assertEquals(0, board.getLastMovePoints());

            //Valor frontera: bloque ya en el borde → no se mueve
            int[][] borde = { {2,0,0,0},
                            {0,0,0,0},
                            {0,0,0,0},
                            {0,0,0,0} };
            board = new Board(borde);
            assertFalse(board.move(Direction.LEFT));
            assertArrayEquals(borde, board.toInts());
            assertEquals(0, board.getLastMovePoints());

            //Valor frontera: bloque a una casilla del borde → se mueve
            int[][] unaCasilla = { {0,2,0,0},
                            {0,0,0,0},
                            {0,0,0,0},
                            {0,0,0,0} };
            board = new Board(unaCasilla);
            assertTrue(board.move(Direction.LEFT));
            assertArrayEquals(borde, board.toInts());
            assertEquals(0, board.getLastMovePoints());

            //Valor frontera: fusión máxima 1024 + 1024 = 2048
            int[][] maximo = { {1024,1024,0,0},
                            {0,0,0,0},
                            {0,0,0,0},
                            {0,0,0,0} };
            int[][] maximoEsperado = { {2048,0,0,0},
                            {0,0,0,0},
                            {0,0,0,0},
                            {0,0,0,0} };
            board = new Board(maximo);
            assertTrue(board.move(Direction.LEFT));
            assertArrayEquals(maximoEsperado, board.toInts());
            assertEquals(2048, board.getLastMovePoints());

            //Valor frontera: tres iguales → solo se fusiona la primera pareja
            int[][] tres = { {2,2,2,0},
                            {0,0,0,0},
                            {0,0,0,0},
                            {0,0,0,0} };
            int[][] tresEsperado = { {4,2,0,0},
                            {0,0,0,0},
                            {0,0,0,0},
                            {0,0,0,0} };
            board = new Board(tres);
            assertTrue(board.move(Direction.LEFT));
            assertArrayEquals(tresEsperado, board.toInts());
            assertEquals(4, board.getLastMovePoints());

            //Partición dirección RIGHT: fusiona hacia la derecha
            int[][] right = { {0,0,2,2},
                            {0,0,0,0},
                            {0,0,0,0},
                            {0,0,0,0} };
            int[][] rightEsperado = { {0,0,0,4},
                            {0,0,0,0},
                            {0,0,0,0},
                            {0,0,0,0} };
            board = new Board(right);
            assertTrue(board.move(Direction.RIGHT));
            assertArrayEquals(rightEsperado, board.toInts());
            assertEquals(4, board.getLastMovePoints());

            //Partición dirección UP: fusiona hacia arriba
            int[][] up = { {0,0,0,0},
                            {0,0,0,0},
                            {2,0,0,0},
                            {2,0,0,0} };
            int[][] upEsperado = { {4,0,0,0},
                            {0,0,0,0},
                            {0,0,0,0},
                            {0,0,0,0} };
            board = new Board(up);
            assertTrue(board.move(Direction.UP));
            assertArrayEquals(upEsperado, board.toInts());
            assertEquals(4, board.getLastMovePoints());

            //Partición dirección DOWN: fusiona hacia abajo
            int[][] down = { {2,0,0,0},
                            {2,0,0,0},
                            {0,0,0,0},
                            {0,0,0,0} };
            int[][] downEsperado = { {0,0,0,0},
                            {0,0,0,0},
                            {0,0,0,0},
                            {4,0,0,0} };
            board = new Board(down);
            assertTrue(board.move(Direction.DOWN));
            assertArrayEquals(downEsperado, board.toInts());
            assertEquals(4, board.getLastMovePoints());

            //Varias líneas a la vez: los puntos de todas las filas se suman
            int[][] varias = { {2,2,0,0},
                            {4,4,0,0},
                            {0,0,0,0},
                            {8,8,0,0} };
            int[][] variasEsperado = { {4,0,0,0},
                            {8,0,0,0},
                            {0,0,0,0},
                            {16,0,0,0} };
            board = new Board(varias);
            assertTrue(board.move(Direction.LEFT));
            assertArrayEquals(variasEsperado, board.toInts());
            assertEquals(28, board.getLastMovePoints());     //4 + 8 + 16
    }
    
    private Block[] lineaVacia() {
        return new Block[]{new Block(), new Block(), new Block(), new Block()};
    }
    
    private boolean jumpAssertMove(Board board, Direction dir) {
        try {
                board.move(dir);                //probamos move
                return false;                   //si llega aquí, no ha saltado la postcondición
        } catch (AssertionError e) {        //si caza el error
                return true;                    //ha saltado la postcondición
        }
}

    @Test
    void testMoveMock() {
            Board board;
            MockLineMerger mock;
            List<MergeResult> respuestas;

            //Mock: ninguna línea cambia → move devuelve false, 0 puntos y llama 4 veces al merger
            board = new Board();
            respuestas = new ArrayList<>();
            respuestas.add(new MergeResult(lineaVacia(), 0, false));
            respuestas.add(new MergeResult(lineaVacia(), 0, false));
            respuestas.add(new MergeResult(lineaVacia(), 0, false));
            respuestas.add(new MergeResult(lineaVacia(), 0, false));
            mock = new MockLineMerger(respuestas);
            board.setMerger(mock);
            assertFalse(board.move(Direction.LEFT));
            assertEquals(0, board.getLastMovePoints());
            assertEquals(4, mock.getLlamadas());                  //una llamada por línea

            //Mock: solo cambia la línea 0 → move devuelve true y coloca en el tablero lo que devuelve el merger
            board = new Board();
            respuestas = new ArrayList<>();
            respuestas.add(new MergeResult(new Block[]{new Block(4), new Block(), new Block(), new Block()}, 4, true));
            respuestas.add(new MergeResult(lineaVacia(), 0, false));
            respuestas.add(new MergeResult(lineaVacia(), 0, false));
            respuestas.add(new MergeResult(lineaVacia(), 0, false));
            mock = new MockLineMerger(respuestas);
            board.setMerger(mock);
            assertTrue(board.move(Direction.LEFT));
            int[][] esperado = { {4,0,0,0},
                            {0,0,0,0},
                            {0,0,0,0},
                            {0,0,0,0} };
            assertArrayEquals(esperado, board.toInts());          //setLine coloca la línea del merger
            assertEquals(4, board.getLastMovePoints());

            //Mock: puntos en varias líneas → lastMovePoints es la suma de todas
            board = new Board();
            respuestas = new ArrayList<>();
            respuestas.add(new MergeResult(lineaVacia(), 4, true));
            respuestas.add(new MergeResult(lineaVacia(), 8, true));
            respuestas.add(new MergeResult(lineaVacia(), 0, false));
            respuestas.add(new MergeResult(lineaVacia(), 16, true));
            mock = new MockLineMerger(respuestas);
            board.setMerger(mock);
            assertTrue(board.move(Direction.LEFT));
            assertEquals(28, board.getLastMovePoints());          //4 + 8 + 0 + 16

            //Mock: comprobamos que move le pasa al merger las líneas correctas (UP = columnas)
            int[][] valores = { {2,4,8,16},
                            {32,64,128,256},
                            {512,1024,2048,4096},
                            {8192,16384,32768,65536} };
            board = new Board(valores);
            respuestas = new ArrayList<>();
            respuestas.add(new MergeResult(board.getLine(0, Direction.UP), 0, false));
            respuestas.add(new MergeResult(board.getLine(1, Direction.UP), 0, false));
            respuestas.add(new MergeResult(board.getLine(2, Direction.UP), 0, false));
            respuestas.add(new MergeResult(board.getLine(3, Direction.UP), 0, false));
            mock = new MockLineMerger(respuestas);
            board.setMerger(mock);
            assertFalse(board.move(Direction.UP));
            assertArrayEquals(new int[]{2,32,512,8192}, lineToInts(mock.getLineaRecibida(0)));     //columna 0
            assertArrayEquals(new int[]{16,256,4096,65536}, lineToInts(mock.getLineaRecibida(3))); //columna 3
            assertArrayEquals(valores, board.toInts());           //no ha cambiado nada
            
          //Postcondición: el mock dice "no ha cambiado", pero devuelve una línea diferente → el tablero cambia y salta
            board = new Board();
            respuestas = new ArrayList<>();
            respuestas.add(new MergeResult(new Block[]{new Block(2), new Block(), new Block(), new Block()}, 0, false));
            respuestas.add(new MergeResult(lineaVacia(), 0, false));
            respuestas.add(new MergeResult(lineaVacia(), 0, false));
            respuestas.add(new MergeResult(lineaVacia(), 0, false));
            board.setMerger(new MockLineMerger(respuestas));
            assertTrue(jumpAssertMove(board, Direction.LEFT));       //Postcondición: si devuelve false, el tablero tiene que quedar igual

            //Postcondición: el mock devuelve puntos negativos → salta lastMovePoints >= 0
            board = new Board();
            respuestas = new ArrayList<>();
            respuestas.add(new MergeResult(lineaVacia(), -4, true));
            respuestas.add(new MergeResult(lineaVacia(), 0, false));
            respuestas.add(new MergeResult(lineaVacia(), 0, false));
            respuestas.add(new MergeResult(lineaVacia(), 0, false));
            board.setMerger(new MockLineMerger(respuestas));
            assertTrue(jumpAssertMove(board, Direction.LEFT));       //Postcondición: lastMovePoints >= 0
    }
    
    @Test
    void testMovePairwise() {
            //Pairwise: A = dirección (4), B = nada/desplaza/fusiona (3), C = bloques en una línea/en las cuatro (2)
            //24 combinaciones posibles -> 12 casos cubren todas las parejas A-B, A-C y B-C
            int[][][] inicial = {
                    {{2,4,0,0},{0,0,0,0},{0,0,0,0},{0,0,0,0}},      //1  LEFT  nada      una
                    {{0,0,0,2},{0,4,0,0},{0,0,8,0},{0,2,0,4}},      //2  LEFT  desplaza  cuatro
                    {{0,0,0,0},{2,2,0,0},{0,0,0,0},{0,0,0,0}},      //3  LEFT  fusiona   una
                    {{0,0,0,2},{0,0,2,4},{0,8,4,2},{2,4,8,16}},     //4  RIGHT nada      cuatro
                    {{0,0,0,0},{0,0,0,0},{4,0,0,0},{0,0,0,0}},      //5  RIGHT desplaza  una
                    {{2,2,0,0},{0,4,0,4},{8,8,8,8},{2,0,0,2}},      //6  RIGHT fusiona   cuatro
                    {{2,0,0,0},{4,0,0,0},{0,0,0,0},{0,0,0,0}},      //7  UP    nada      una
                    {{0,0,0,0},{0,4,0,2},{0,0,8,0},{2,0,0,4}},      //8  UP    desplaza  cuatro
                    {{0,0,0,0},{0,0,0,2},{0,0,0,0},{0,0,0,2}},      //9  UP    fusiona   una
                    {{0,0,0,2},{0,0,8,4},{0,2,4,8},{2,4,2,16}},     //10 DOWN  nada      cuatro
                    {{0,0,4,0},{0,0,0,0},{0,0,0,0},{0,0,0,0}},      //11 DOWN  desplaza  una
                    {{2,0,8,2},{2,4,8,0},{0,0,8,0},{0,4,8,2}} };    //12 DOWN  fusiona   cuatro
            Direction[] dirs = {Direction.LEFT, Direction.LEFT, Direction.LEFT,
                    Direction.RIGHT, Direction.RIGHT, Direction.RIGHT,
                    Direction.UP, Direction.UP, Direction.UP,
                    Direction.DOWN, Direction.DOWN, Direction.DOWN};
            int[][][] esperado = {
                    {{2,4,0,0},{0,0,0,0},{0,0,0,0},{0,0,0,0}},
                    {{2,0,0,0},{4,0,0,0},{8,0,0,0},{2,4,0,0}},
                    {{0,0,0,0},{4,0,0,0},{0,0,0,0},{0,0,0,0}},
                    {{0,0,0,2},{0,0,2,4},{0,8,4,2},{2,4,8,16}},
                    {{0,0,0,0},{0,0,0,0},{0,0,0,4},{0,0,0,0}},
                    {{0,0,0,4},{0,0,0,8},{0,0,16,16},{0,0,0,4}},
                    {{2,0,0,0},{4,0,0,0},{0,0,0,0},{0,0,0,0}},
                    {{2,4,8,2},{0,0,0,4},{0,0,0,0},{0,0,0,0}},
                    {{0,0,0,4},{0,0,0,0},{0,0,0,0},{0,0,0,0}},
                    {{0,0,0,2},{0,0,8,4},{0,2,4,8},{2,4,2,16}},
                    {{0,0,0,0},{0,0,0,0},{0,0,0,0},{0,0,4,0}},
                    {{0,0,0,0},{0,0,0,0},{0,0,16,0},{4,8,16,4}} };
            boolean[] cambia = {false, true, true, false, true, true, false, true, true, false, true, true};
            int[] puntos =     {0, 0, 4, 0, 0, 48, 0, 0, 4, 0, 0, 48};

            for (int k = 0; k < inicial.length; k++) {
                    Board board = new Board(inicial[k]);
                    assertEquals(cambia[k], board.move(dirs[k]));
                    assertArrayEquals(esperado[k], board.toInts());
                    assertEquals(puntos[k], board.getLastMovePoints());
            }
    }
}



