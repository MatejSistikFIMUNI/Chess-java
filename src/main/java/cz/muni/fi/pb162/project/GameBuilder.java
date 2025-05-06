package cz.muni.fi.pb162.project;


/**
 * Abstract class representing a builder for creating a game instance.
 * This class follows the builder pattern and allows for step-by-step
 * creation of a game by adding players and pieces to the board.
 * @author Matej Šištík
 * @param <T> The type of the game that this builder creates.
 */
public abstract class GameBuilder<T extends Game> {
        private Player playerOne;
        private Player playerTwo;
        private final Board board = new Board();
        /**
         * Adds a player to the game. The first call sets playerOne,
         * the second call sets playerTwo.
         *
         * @param player the player to be added.
         * @return the current instance of the builder.
         */
        public GameBuilder<T> addPlayer(Player player){
            if (getPlayerOne() == null) {
                this.playerOne = player;
            } else if (getPlayerTwo() == null) {
                this.playerTwo = player;
            }
            return this;
        }
        /**
         * Adds a piece to the game board at a specified position.
         *
         * @param pos   the position where the piece should be placed.
         * @param piece the piece to place on the board.
         * @return the current instance of the builder.
         */
        public GameBuilder<T> addPieceToBoard(Position pos, Piece piece) {
            board.putPieceOnBoard(pos, piece);
            return this;
        }
        protected Player getPlayerOne(){
            return this.playerOne;
        }
        protected Player getPlayerTwo(){
            return this.playerTwo;
        }
        protected Board getBoard(){
            return board;
        }
        protected Player setPlayerOne(Player playerOne) {
            this.playerOne = playerOne;
            return this.playerOne;
        }
        protected Player setPlayerTwo(Player playerTwo) {
            this.playerTwo = playerTwo;
            return this.playerTwo;
        }

        /**
         * Builds and returns an instance of the game.
         *
         * @return an instance of the game of type T.
         */
        public abstract T build();
}
