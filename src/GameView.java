//Vista del juego: el controlador le pasa el estado y ella solo lo muestra
public interface GameView {
        void render(int[][] board, int score);   //dibuja el tablero y el score
        void showWin();                          //avisa de que se ha llegado a 2048
        void showGameOver();                     //avisa de que no quedan movimientos
}