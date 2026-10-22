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
	
	
	public Game(int score, Board board, RandomGenerator random);
	
	public int getScore();
	public boolean isGameWon();
	public boolean isGameOver();
	public Board getBoard();
	
	public void start();                  //partida empieza desde 0 con los 2 bloques iniciales
	public boolean move(Direction dir);   //actualiza tablero, si cambia modifica score, comprueba gameOver y gameWon
	public void generateRandomBlock();    //genera bloque random
	public void restart();                //tablero nuevo y vuelta a empezar
	
	private boolean invariant();
}
 