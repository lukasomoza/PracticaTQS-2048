 import java.util.List;
 import java.util.ArrayList;
 
 //Tablero del juego, comprueba funcionalidad e implementa la jugabilidad

public class Board {
	public static final int SIZE = 4;        //tamaño del tablero 

	private Block[][] board;                 //tablero del juego, matriz de "Blocks" 4*4 [FILAS][COLUMNAS]
	private LineMerger merger;               //atributo que unirá las filas o columnas dependiendo el movimineto
	private int lastMovePoints;              //tiene los puntos que se ganaron en el ultimo movimiento
	
	public Board();                          //constructor del tablero
	public Board(int[][] otherBoardInts);        //construye el tablero a partir de otro tablero que le pasan como parámetro
	
	public Block getBlock(int fila, int columna);   
	public void setBlock(int fila, int columna, Block b);
	public int getLastMovePoints();
	
	public boolean isFull();                  //comprueba que el tablero esté lleno
	public List<int[]> getEmptyCells();       //devuelve las casillas que estan vacias
	public boolean contains(int value);       //true si hay ya una casilla con ese valor 
	public boolean canMove();    			  //true si hay alguna casilla vacía o dos vecinas iguales
	public boolean move(Direction dir);       //extrae, fusiona y coloca fila/columna, devuelve true si cambió para actualizar puntos
	public int[][] toInts();                  //devuelve tablero como ints
	
	private Block[] getLine(int i, Direction dir);
	private void setLine(int i, Direction dir, Block[] line);   // vuelve a colocar la línea en el tablero	
	private boolean invariant();
}
