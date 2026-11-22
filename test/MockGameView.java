//Mock de GameView: no dibuja nada, solo guarda lo que le pide el controlador para comprobarlo en los tests

public class MockGameView implements GameView {
        private int[][] lastBoard;             //último tablero que se ha pasado a render
        private int lastScore = -1;            //último score que se ha pasado a render (-1 = nunca se ha llamado)
        private int renderCalls = 0;          //cuantas veces se ha llamado a render
        private boolean winShown = false;      //si se ha llamado a showWin
        private boolean gameOverShown = false;   //si se ha llamado a showGameOver

        @Override
        public void render(int[][] board, int score) {
                lastBoard = board;
                lastScore = score;
                renderCalls++;
        }

        @Override
        public void showWin() { winShown = true; }

        @Override
        public void showGameOver() { gameOverShown = true; }

        public int[][] getLastBoard() { return lastBoard; }
        public int getLastScore() { return lastScore; }
        public int getRenderCalls() { return renderCalls; }
        public boolean isWinShown() { return winShown; }
        public boolean isGameOverShown() { return gameOverShown; }
}
