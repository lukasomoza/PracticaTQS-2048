import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class GameController {
    private Game game;          //modelo del juego
    private GameView view;      //vista donde se muestra la partida

    public GameController(Game game, GameView view)
    {
            this.game = game;
            this.view = view;
    }

    public void start();                  //empieza la partida y la muestra
    public void handleKey(char key);      //procesa una tecla del jugador
    Direction toDirection(char key);      //convierte w/a/s/d en una dirección, null si no es válida
}
