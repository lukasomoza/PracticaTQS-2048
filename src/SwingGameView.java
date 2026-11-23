import java.awt.*;
import javax.swing.*;

//vista Swing del juego: muestra el tablero y el score, 
//y pasa las teclas al controlador

public class SwingGameView extends JFrame implements GameView {
        private JLabel scoreLabel;                                         //texto del score
        private JLabel[][] cells = new JLabel[Board.SIZE][Board.SIZE];     //una etiqueta por casilla

        public SwingGameView() {
                setTitle("2048");
                setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);   //cerrar la ventana acaba el programa
                setLayout(new BorderLayout());

                scoreLabel = new JLabel("Score: 0", SwingConstants.CENTER);
                scoreLabel.setFont(new Font("Arial", Font.BOLD, 24));
                add(scoreLabel, BorderLayout.NORTH);              //score arriba
                JLabel help = new JLabel("Flechas / WASD para mover   ·   R para reiniciar", SwingConstants.CENTER);
                add(help, BorderLayout.SOUTH);                    //ayuda abajo

                JPanel grid = new JPanel(new GridLayout(Board.SIZE, Board.SIZE, 5, 5));   //4x4 con 5px de separación
                for (int i = 0; i < Board.SIZE; i++)
                        for (int j = 0; j < Board.SIZE; j++) {
                                cells[i][j] = new JLabel("", SwingConstants.CENTER);
                                cells[i][j].setOpaque(true);              //necesario para que se vea el color de fondo
                                cells[i][j].setFont(new Font("Arial", Font.BOLD, 28));
                                grid.add(cells[i][j]);
                        }
                add(grid, BorderLayout.CENTER);                   //tablero en el centro

                setSize(400, 450);
                setLocationRelativeTo(null);                      //centra la ventana en la pantalla
                setFocusable(true);          //la ventana puede recibir las pulsaciones del teclado
                setResizable(false);         //tamaño fijo para que el tablero no se deforme
        }

        
        public void setController(GameController controller)     //conecta el teclado de la ventana con el controlador
        {
                addKeyListener(new java.awt.event.KeyAdapter() {
                        @Override
                        public void keyPressed(java.awt.event.KeyEvent e) {
                                char key = e.getKeyChar();
                                switch (e.getKeyCode()) {                     //las flechas no tienen carácter: las pasamos a w/a/s/d
                                        case java.awt.event.KeyEvent.VK_UP:    key = 'w'; break;
                                        case java.awt.event.KeyEvent.VK_LEFT:  key = 'a'; break;
                                        case java.awt.event.KeyEvent.VK_DOWN:  key = 's'; break;
                                        case java.awt.event.KeyEvent.VK_RIGHT: key = 'd'; break;
                                }
                                controller.handleKey(key);
                        }
                });
        }

        
        @Override
        public void render(int[][] board, int score) {
                scoreLabel.setText("Score: " + score);
                for (int i = 0; i < Board.SIZE; i++)
                        for (int j = 0; j < Board.SIZE; j++) {
                                int v = board[i][j];
                                cells[i][j].setText(v == 0 ? "" : String.valueOf(v));   //casilla vacía = sin texto
                                cells[i][j].setBackground(colorFor(v));
                        }
        }

        private Color colorFor(int value) {          //color según el valor del bloque
                switch (value) {
                        case 0:    return new Color(205, 193, 180);
                        case 2:    return new Color(238, 228, 218);
                        case 4:    return new Color(237, 224, 200);
                        case 8:    return new Color(242, 177, 121);
                        case 16:   return new Color(245, 149, 99);
                        case 32:   return new Color(246, 124, 95);
                        case 64:   return new Color(246, 94, 59);
                        case 128:  return new Color(237, 207, 114);
                        case 256:  return new Color(237, 204, 97);
                        case 512:  return new Color(237, 200, 80);
                        case 1024: return new Color(237, 197, 63);
                        default:   return new Color(237, 194, 46);        // numero 2048
                }
        } 

        @Override
        public void showWin() {
                JOptionPane.showMessageDialog(this, "¡Has llegado a 2048!", "Victoria", JOptionPane.INFORMATION_MESSAGE);
        }

        @Override
        public void showGameOver() {
                JOptionPane.showMessageDialog(this, "No quedan movimientos. Pulsa R para reiniciar.", "Game Over", JOptionPane.WARNING_MESSAGE);
        }       
}