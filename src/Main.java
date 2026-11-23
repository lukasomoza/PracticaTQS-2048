
public class Main {

	public static void main(String[] args) {
        Game game = new Game();
        SwingGameView view = new SwingGameView();
        GameController controller = new GameController(game, view);
        view.setController(controller);       //la ventana enviará las teclas al controlador
        view.setVisible(true);
        controller.start();                   //empieza la partida y pinta el tablero
}
}
