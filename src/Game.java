import java.util.List;
import java.util.ArrayList;
 
//Representa la logica del juego, cuando se gana o pierde, donde se inicializan los bloques
//como se reinicia, se mueve o se comienza

public class Game {
	public static final int WIN_VALUE = 2048;
	public static final int init_blocks = 2;
	
	private Board board;            //tablero de la partida
	private int score;              //atributo que marca el score actual de la partida, lo va actualizando
	private boolean gameOver;       //atributo que avisa si se perdió la partida4
	private boolean gameWon;        //atributo que avisa si se llego al WIN_VALUE
	private RandomGenerator random; //atributo que genera bloques en posicion random del tablero
	
	
	public Game()
	{
		board = new Board();
		score = 0;
		gameOver = false;
		gameWon = false;
		random = new RandomGenerator();
	}
	
	
	public Game(int score, Board board, RandomGenerator random)
	{
		assert score >= 0 && board != null && random != null;	//precondiciones
		
		this.score = score;
		this.board = board; 
		this.random = random;
		gameOver = false;
		gameWon = false;
		
		assert invariant();      //postcondicion
	}
	
	public int getScore() { return this.score; }
	public boolean isGameWon() { return this.gameWon; }
	public boolean isGameOver() { return this.gameOver; }
	public Board getBoard() { return this.board; }
	
	public void start()              //partida empieza desde 0 con los 2 bloques iniciales
	{
		this.score = 0;
		this.gameOver = false;
		this.gameWon = false;
		for (int i = 0; i < init_blocks; i++)    //genera los 2 bloques iniciales en posiciones random
			generateRandomBlock();
		
		assert invariant();
	}
	
	
	public boolean move(Direction dir)   //actualiza tablero, si cambia modifica score, comprueba gameOver y gameWon
	{
		assert dir != null;                                  //dir no puede ser null
		
		if (gameOver) return false;                          //si el juego acabó ya no se puede mover
		boolean changed = board.move(dir);
		if (changed) {                                       // solo si cambió el estado del tablero se podrá actualizar el score y generar un nuevo bloque
		    score += board.getLastMovePoints();              // actualiza score
		    generateRandomBlock();                           // genera nou bloque 
		    if (board.contains(WIN_VALUE)) gameWon = true;   // comprueba condicion de victoria (llegar a 2048)
		    if (!board.canMove()) gameOver = true;           // si ya no se puede mover en el tablero game over
		}
		return changed;
	}
	
	public void generateRandomBlock()	   //genera bloque random
	{
		List<int[]> emptyIndexs = board.getEmptyCells();
		
		if(emptyIndexs.isEmpty())       //si la lista esta vacia porque no hay ningun index vacio retorna 
			return;
		
		int indexRandom = random.nextInt(emptyIndexs.size());   // índice entre 0 y nº de casillas vacías - 1
	    int iRandom = emptyIndexs.get(indexRandom)[0];           // fila de la casilla vacía elegida
	    int jRandom = emptyIndexs.get(indexRandom)[1];           // columna de la casilla vacía elegida

	    assert board.getBlock(iRandom, jRandom).isEmpty();       // la casilla elegida tiene que estar vacía
	    board.setBlock(iRandom, jRandom, new Block(2));

	    assert invariant();
	}
	
	
	public void restart()              //tablero nuevo y vuelta a empezar
	{
		 board = new Board();    // descarta el tablero anterior
		 start();                // score = 0, gameOver/gameWon = false y genera los init_blocks bloques
	}
	
	private boolean invariant()
	{
		return score >= 0 && board != null && random != null;

	}
}
 