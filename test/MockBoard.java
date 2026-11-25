//Mock hecho a mano de Board: devuelve resultados preparados en move, getLastMovePoints, contains y canMove
//y apunta qué dirección le ha pasado Game

public class MockBoard extends Board {
        private boolean moveResult;          //lo que devolverá move
        private int points;                  //lo que devolverá getLastMovePoints
        private boolean containsResult;      //lo que devolverá contains
        private boolean canMoveResult;       //lo que devolverá canMove
        private Direction lastDirection;     //última dirección que ha recibido move
        private int moveCalls = 0;           //cuántas veces se ha llamado a move

        public MockBoard(boolean moveResult, int points, boolean containsResult, boolean canMoveResult)
        {
                super();                         //tablero vacío real: generateRandomBlock podrá poner bloques
                this.moveResult = moveResult;
                this.points = points;
                this.containsResult = containsResult;
                this.canMoveResult = canMoveResult;
        }

        @Override
        public boolean move(Direction dir)
        {
                moveCalls++;
                lastDirection = dir;
                return moveResult;               //no mueve nada: devuelve lo preparado
        }

        @Override
        public int getLastMovePoints() { return points; }

        @Override
        public boolean contains(int value) { return containsResult; }

        @Override
        public boolean canMove() { return canMoveResult; }

        public Direction getLastDirection() { return lastDirection; }
        public int getMoveCalls() { return moveCalls; }
}