import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class GameControllerTest {

        @Test
        void testToDirection() {
                GameController controller = new GameController(null, null);    //toDirection no usa ni el Game ni la vista

                char[] teclas =          {'w', 'a', 's', 'd', 'W', 'A', 'S', 'D', 'x', 'q', '1', ' '};
                Direction[] esperados =  {Direction.UP, Direction.LEFT, Direction.DOWN, Direction.RIGHT,
                                          Direction.UP, Direction.LEFT, Direction.DOWN, Direction.RIGHT,
                                          null, null, null, null};

                for(int k = 0; k < teclas.length; k++)
                        assertEquals(esperados[k], controller.toDirection(teclas[k]));   //Data-driven: cada tecla con su dirección esperada
        }
}
