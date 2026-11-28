
//Mock hecho a mano de Game: devuelve resultados preparados en getScore, isGameWon e isGameOver
//y apunta qué métodos le ha llamado el GameController y con qué dirección

public class MockGame extends Game {
        private int score;                   //lo que devolverá getScore
        private boolean won;                 //lo que devolverá isGameWon
        private boolean over;                //lo que devolverá isGameOver
        private Direction lastDirection;     //última dirección que ha recibido move
        private int moveCalls = 0;           //cuántas veces se ha llamado a move
        private int startCalls = 0;          //cuántas veces se ha llamado a start
        private int restartCalls = 0;        //cuántas veces se ha llamado a restart

        public MockGame(int score, boolean won, boolean over)
        {
                super();                         //Game real con tablero vacío: getBoard().toInts() funcionará
                this.score = score;
                this.won = won;
                this.over = over;
        }

        @Override
        public boolean move(Direction dir)
        {
                moveCalls++;
                lastDirection = dir;
                return true;                     //no mueve nada: solo apunta la llamada
        }

        @Override
        public void start() { startCalls++; }

        @Override
        public void restart() { restartCalls++; }

        @Override
        public int getScore() { return score; }

        @Override
        public boolean isGameWon() { return won; }

        @Override
        public boolean isGameOver() { return over; }

        public Direction getLastDirection() { return lastDirection; }
        public int getMoveCalls() { return moveCalls; }
        public int getStartCalls() { return startCalls; }
        public int getRestartCalls() { return restartCalls; }
}
