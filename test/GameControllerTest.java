import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class GameControllerTest {

        @Test
        void testToDirection() {
        	GameController controller = new GameController(null, null);    //toDirection no usa ni el Game ni la vista

            //v1: particiones (w/a/s/d, mayúsculas, otras teclas)
            //v2: valores frontera (letras vecinas de w/a/s/d) y la R de reiniciar
            char[] teclas =          {'w', 'a', 's', 'd', 'W', 'A', 'S', 'D', 'x', 'q', '1', ' ',
                                      'v', '`', 'b', 'r', 't', 'c', 'e', 'V', 'X', 'R'};
            Direction[] esperados =  {Direction.UP, Direction.LEFT, Direction.DOWN, Direction.RIGHT,
                                      Direction.UP, Direction.LEFT, Direction.DOWN, Direction.RIGHT,
                                      null, null, null, null,
                                      null, null, null, null, null, null, null, null, null, null};

            for(int k = 0; k < teclas.length; k++)
                    assertEquals(esperados[k], controller.toDirection(teclas[k]));   //Data-driven: cada tecla con su dirección esperada
                
                
        }
        
        @Test
        void testHandleKey() {
                MockGameView view;
                Game game;
                GameController controller;

                //Partición: tecla de dirección → mueve, sale bloque nuevo y pinta
                int[][] inicio = { {0,0,0,2},
                                {0,0,0,0},
                                {0,0,0,0},
                                {0,0,0,0} };
                view = new MockGameView();
                game = new Game(0, new Board(inicio), new MockRandomGenerator(0));   //el bloque nuevo irá a la primera casilla vacía
                controller = new GameController(game, view);
                controller.handleKey('a');
                int[][] esperado = { {2,2,0,0},           //el 2 se mueve a la izquierda y sale un 2 nuevo en (0,1)
                                {0,0,0,0},
                                {0,0,0,0},
                                {0,0,0,0} };
                assertEquals(1, view.getRenderCalls());                  //ha pintado una vez
                assertArrayEquals(esperado, view.getLastBoard());        //ha pintado el tablero después de mover

                //Partición: tecla no válida → no hace nada
                view = new MockGameView();
                game = new Game(0, new Board(inicio), new MockRandomGenerator(0));
                controller = new GameController(game, view);
                controller.handleKey('x');
                assertEquals(0, view.getRenderCalls());                  //no ha pintado
                assertArrayEquals(inicio, game.getBoard().toInts());     //el tablero no ha cambiado

                //Partición: tecla R → reinicia la partida (score 0) y pinta
                view = new MockGameView();
                game = new Game(50, new Board(inicio), new MockRandomGenerator(0, 0));   //restart genera 2 bloques
                controller = new GameController(game, view);
                controller.handleKey('r');
                assertEquals(0, game.getScore());                        //el score vuelve a 0
                assertEquals(1, view.getRenderCalls());
                assertEquals(0, view.getLastScore());                    //ha pintado el score reiniciado

                //Partición: movimiento que llega a 2048 → muestra la victoria
                int[][] casiGana = { {1024,1024,0,0},
                                {0,0,0,0},
                                {0,0,0,0},
                                {0,0,0,0} };
                view = new MockGameView();
                game = new Game(0, new Board(casiGana), new MockRandomGenerator(0));
                controller = new GameController(game, view);
                controller.handleKey('a');
                assertTrue(view.isWinShown());                           //ha mostrado "has ganado"
                assertFalse(view.isGameOverShown());
                
              //v2 - Partición: movimiento que deja el tablero sin movimientos → muestra game over
                int[][] casiPierde = { {2,    4,    8,   16},
                                {32,   64,   128, 256},
                                {512,  1024, 2,   4},
                                {8,    16,   32,  0} };       //con RIGHT, la última fila se mueve y el bloque nuevo va a (3,0)
                view = new MockGameView();
                game = new Game(0, new Board(casiPierde), new MockRandomGenerator(0));
                controller = new GameController(game, view);
                controller.handleKey('d');
                assertTrue(view.isGameOverShown());                      //ha mostrado "game over"
                assertFalse(view.isWinShown());

                //v2 - Valor frontera: R mayúscula también reinicia
                view = new MockGameView();
                game = new Game(50, new Board(inicio), new MockRandomGenerator(0, 0));
                controller = new GameController(game, view);
                controller.handleKey('R');
                assertEquals(0, game.getScore());
                assertEquals(1, view.getRenderCalls());

                //v2 - Partición: dirección válida pero el tablero no cambia → pinta igual, sin victoria ni game over
                int[][] colocado = { {2,0,0,0},
                                {0,0,0,0},
                                {0,0,0,0},
                                {0,0,0,0} };
                view = new MockGameView();
                game = new Game(0, new Board(colocado), new MockRandomGenerator(0));
                controller = new GameController(game, view);
                controller.handleKey('a');
                assertArrayEquals(colocado, view.getLastBoard());        //no ha salido ningún bloque nuevo
                assertFalse(view.isWinShown());
                assertFalse(view.isGameOverShown());
        }
        
        @Test
        void testStart() {
                MockGameView view = new MockGameView();
                Game game = new Game(0, new Board(), new MockRandomGenerator(0, 0));   //start genera 2 bloques: (0,0) y (0,1)
                GameController controller = new GameController(game, view);
                controller.start();
                int[][] esperado = { {2,2,0,0},
                                {0,0,0,0},
                                {0,0,0,0},
                                {0,0,0,0} };
                assertEquals(1, view.getRenderCalls());                  //ha pintado una vez
                assertArrayEquals(esperado, view.getLastBoard());        //con los 2 bloques iniciales
                assertEquals(0, view.getLastScore());                    //y score 0
        }
        
        
        @Test
        void testHandleKeyMockGame() {
                //Caso 1: tecla de movimiento -> llama a move con la dirección correcta y pinta
                MockGame game = new MockGame(16, false, false);
                MockGameView view = new MockGameView();
                GameController controller = new GameController(game, view);
                controller.handleKey('a');
                assertEquals(1, game.getMoveCalls());
                assertEquals(Direction.LEFT, game.getLastDirection());
                assertEquals(1, view.getRenderCalls());
                assertEquals(16, view.getLastScore());                   //pinta el score que le da Game
                assertFalse(view.isWinShown());
                assertFalse(view.isGameOverShown());

                //Caso 2: tecla inválida -> no llama a move ni pinta
                game = new MockGame(0, false, false);
                view = new MockGameView();
                controller = new GameController(game, view);
                controller.handleKey('x');
                assertEquals(0, game.getMoveCalls());
                assertEquals(0, view.getRenderCalls());

                //Caso 3: 'r' -> llama a restart, no a move, y no comprueba victoria aunque esté ganado
                game = new MockGame(0, true, false);
                view = new MockGameView();
                controller = new GameController(game, view);
                controller.handleKey('r');
                assertEquals(1, game.getRestartCalls());
                assertEquals(0, game.getMoveCalls());
                assertEquals(1, view.getRenderCalls());
                assertFalse(view.isWinShown());

                //Caso 4: partida ganada -> showWin
                game = new MockGame(2048, true, false);
                view = new MockGameView();
                controller = new GameController(game, view);
                controller.handleKey('w');
                assertEquals(Direction.UP, game.getLastDirection());
                assertTrue(view.isWinShown());
                assertFalse(view.isGameOverShown());

                //Caso 5: partida perdida -> showGameOver
                game = new MockGame(100, false, true);
                view = new MockGameView();
                controller = new GameController(game, view);
                controller.handleKey('s');
                assertEquals(Direction.DOWN, game.getLastDirection());
                assertFalse(view.isWinShown());
                assertTrue(view.isGameOverShown());

                //Caso 6: ganada y perdida a la vez -> solo showWin (el else if da prioridad a ganar)
                game = new MockGame(2048, true, true);
                view = new MockGameView();
                controller = new GameController(game, view);
                controller.handleKey('D');
                assertEquals(Direction.RIGHT, game.getLastDirection());
                assertTrue(view.isWinShown());
                assertFalse(view.isGameOverShown());

                //Caso 7: start -> llama a start de Game una vez y pinta
                game = new MockGame(0, false, false);
                view = new MockGameView();
                controller = new GameController(game, view);
                controller.start();
                assertEquals(1, game.getStartCalls());
                assertEquals(1, view.getRenderCalls());
        }
}
