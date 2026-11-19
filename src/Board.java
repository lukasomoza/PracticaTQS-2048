import java.util.List;
import java.util.ArrayList;

//Tablero del juego, comprueba funcionalidad e implementa la jugabilidad

public class Board {
	public static final int SIZE = 4;        //tamaño del tablero 


	private Block[][] board;                 //tablero del juego, matriz de "Blocks" 4*4 [FILAS][COLUMNAS]
	private Merger merger;               //atributo que unirá las filas o columnas dependiendo el movimineto
	private int lastMovePoints;              //tiene los puntos que se ganaron en el ultimo movimiento

	public Board() {
		lastMovePoints = 0;
		merger = new LineMerger();
		board = new Block[SIZE][SIZE];       // Se crea la matriz SIZExSIZE
		for(int i = 0; i < SIZE; i++)        //recorremos el tablero
		{
			for(int j = 0; j < SIZE; j++)
			{
				board[i][j] = new Block();	     //Para cada cassila que crea un bloque.
			}
		}
		assert invariant();
	}
	private boolean Valid(int[][] otherBoard ) {
		if(otherBoard == null || otherBoard.length != SIZE)  // comprobar si matriz no es null y que las filas son SIZE
			return false;
		for(int i = 0; i < SIZE; i++)
		{
			if(otherBoard[i] == null || otherBoard[i].length != SIZE) // comprobar que una fila entera no es null y que las columnas son SIZE
				return false;
		}

		return true;
	}

	public Board(int[][] otherBoardInts)       //construye el tablero a partir de otro tablero que le pasan como parámetro
	{
		assert(Valid(otherBoardInts));         //Precondición
		lastMovePoints = 0;
		merger = new LineMerger();
		board = new Block[SIZE][SIZE];
		for(int i = 0; i < SIZE; i++)        //recorremos el tablero
		{
			for(int j = 0; j < SIZE; j++)
			{
				this.setBlock(i, j, new Block(otherBoardInts[i][j]));  // añadimos el bloque de un tablero al otro.
			}
		} 
		assert invariant();                   //Comprobamos que todo este bien
	}
	
	public void setMerger(Merger merger) { this.merger = merger; }

	public Block getBlock(int fila, int columna) {return board[fila][columna];}
	public void setBlock(int fila, int columna, Block b) {
		assert(fila >= 0 && fila <= SIZE - 1 && columna >=0 && columna <= SIZE -1 && b != null);     //Precondición: Filas y columnas dentro del tablero y bloque que no sea null
		board[fila][columna] = b;

	}	
	public int getLastMovePoints() {return lastMovePoints;}

	public boolean isFull()                 //comprueba que el tablero esté lleno
	{
		assert invariant();

		for(int i = 0; i < SIZE; i++) {
			for(int j = 0; j < SIZE; j++) {
				if(board[i][j].isEmpty())   //Comprueba si cada bloque esta vacio
					return false;
			}
		}
		return true;
	}
	public List<int[]> getEmptyCells()       //devuelve las casillas que estan vacias
	{
		ArrayList<int[]> list = new ArrayList<>();

		for(int i = 0;i < SIZE; i++)
		{
			for(int j = 0;j < SIZE; j++) {
				if(board[i][j].isEmpty())    //Comprobamos si la posición esta vacia
					list.add(new int[] {i,j}); // Añadimos la posición a la lista
			}
		}
		return list;
	}
	public boolean contains(int value)        //true si hay ya una casilla con ese valor 
	{
		assert invariant();
		for(int i = 0; i < SIZE; i++)
		{
			for(int j = 0; j < SIZE; j++)
			{
				if(board[i][j].getValue() == value)
					return true;
			}
		}
		return false;
	}

	public boolean canMove()    			  //true si hay alguna casilla vacía o dos vecinas iguales
	{
		assert invariant();
		for(int i = 0;i < SIZE; i++)
		{
			for(int j = 0;j < SIZE; j++) {
				if(board[i][j].isEmpty()||(i+1 < SIZE && board[i][j].canMergeWith(board[i+1][j]))
						||(j+1 < SIZE && board[i][j].canMergeWith(board[i][j+1])))
					return true;

			}
		}
		return false;
	}
	
	private boolean sameBoard(int[][] antes)          //comprueba si el tablero actual es igual que la foto de antes
	{
	        int[][] ahora = toInts();
	        for(int i = 0; i < SIZE; i++)
	        {
	                for(int j = 0; j < SIZE; j++)
	                {
	                        if(antes[i][j] != ahora[i][j])
	                                return false;
	                }
	        }
	        return true;
	}
	
	public boolean move(Direction dir)       //extrae, fusiona y coloca fila/columna, devuelve true si cambió para actualizar puntos
	{
	        int[][] boardPost = toInts();                       //foto del tablero antes de mover (copia, no referencia)
	        lastMovePoints = 0;
	        boolean changed = false;

	        for(int i = 0; i < SIZE; i++)
	        {
	                Block[] linia = getLine(i,dir);
	                MergeResult liniaRes = merger.mergeLine(linia);     //mergeLine devuelve un MergeResult
	                setLine(i,dir,liniaRes.line());                     //colocamos la línea resultante
	                lastMovePoints += liniaRes.points();                //+= para sumar los puntos de todas las líneas
	                if(liniaRes.changed())
	                        changed = true;
	        }

	        assert (invariant() && lastMovePoints >= 0);            //Postcondición: tablero válido y puntos no negativos

	        if(!changed)
	        {
	        	assert (sameBoard(boardPost) && lastMovePoints == 0);     //Postcondición: si no cambia, tablero igual y 0 puntos
	                return false;
	        }
	        return true;
	}

	public int[][] toInts()                   //devuelve tablero como ints
	{
		assert invariant();
		int[][] matrix = new int[SIZE][SIZE];

		for(int i = 0; i < SIZE; i++) {
			for(int j = 0; j < SIZE; j++)
			{
				matrix[i][j] = board[i][j].getValue();
			}
		}
		return matrix;
	}

	Block[] getLine(int i, Direction dir)      //devuelve la línea i orientada para que LineMerger la mueva hacia la posición 0
	{
		assert i >= 0 && i < SIZE && dir != null;   //Precondición: línea dentro del tablero y dirección no null
		Block[] block = new Block[SIZE];

		for(int j = 0; j < SIZE; j++)
		{
			if(dir == Direction.LEFT)
				block[j] = board[i][j];                 //fila i tal cual
			else if(dir == Direction.RIGHT)
				block[j] = board[i][SIZE - 1 - j];      //fila i al revés
			else if(dir == Direction.UP)
				block[j] = board[j][i];                 //columna i de arriba a abajo
			else
				block[j] = board[SIZE - 1 - j][i];      //DOWN: columna i de abajo a arriba
		}
		return block;
	}
	void setLine(int i, Direction dir, Block[] line)   // vuelve a colocar la línea en el tablero
	{
		for(int j = 0; j < SIZE; j++)
        {
                if(dir == Direction.LEFT)
                        board[i][j] = line[j];                  //fila i tal cual
                else if(dir == Direction.RIGHT)
                        board[i][SIZE - 1 - j] = line[j];       //fila i al revés
                else if(dir == Direction.UP)
                        board[j][i] = line[j];                  //columna i de arriba a abajo
                else
                        board[SIZE - 1 - j][i] = line[j];       //DOWN: columna i de abajo a arriba
        }
	}

	private boolean invariant() {       //el tablero siempre existe, es SIZE*SIZE y no tiene casillas null
		if(board == null)               //el tablero no se ha creado
			return false;

		if(board.length != SIZE)        //el tablero no tiene SIZE filas
			return false;

		for(int i = 0; i < SIZE; i++)
		{
			if(board[i] == null || board[i].length != SIZE)   //la fila no existe o no tiene SIZE columnas
				return false;

			for(int j = 0; j < SIZE; j++)
			{
				if(board[i][j] == null)     //hay una casilla sin bloque
					return false;
			}
		}

		return true;                    //se cumplen todas las condiciones
	}

}
