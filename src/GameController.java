

public class GameController {
    private Game game;          //modelo del juego
    private GameView view;      //vista donde se muestra la partida

    public GameController(Game game, GameView view)
    {
            this.game = game;
            this.view = view;
    }

    public void start()                      //empieza la partida y la muestra
    {
            game.start();
            view.render(game.getBoard().toInts(), game.getScore());
    }
    
    
    public void handleKey(char key)      //procesa una tecla del jugador
    {
    	if(key == 'r' || key == 'R')         //R: reiniciar la partida
        {
                game.restart();
                view.render(game.getBoard().toInts(), game.getScore());
                return;
        }

        Direction dir = toDirection(key);
        if(dir == null)                      //tecla no válida: no hacemos nada
                return;

        game.move(dir);
        view.render(game.getBoard().toInts(), game.getScore());   //pintamos el estado después de mover

        if(game.isGameWon())
                view.showWin();                  //se ha llegado a 2048
        else if(game.isGameOver())
                view.showGameOver();             //no quedan movimientos
    }
    
    
    Direction toDirection(char key)      //convierte w/a/s/d en una dirección, null si no es válida
    {
    	char k = Character.toLowerCase(key);    //así también aceptamos mayúsculas

        if(k == 'w')
                return Direction.UP;
        else if(k == 'a')
                return Direction.LEFT;
        else if(k == 's')
                return Direction.DOWN;
        else if(k == 'd')
                return Direction.RIGHT;

        return null;                            //tecla no válida
    }
}
