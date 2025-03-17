package cz.muni.fi.pb162.project;
/**
 * Represents a general game implementation that follows the Playable interface.
 * This class manages players, game state, and board setup.
 * It also provides logic for determining turns and making moves.
 *
 * @author Matej Šištík
 */
public class Game implements Playable {
    private final Player playerOne;
    private final Player playerTwo;
    private final Board board;
    private StateOfGame stateOfGame = StateOfGame.PLAYING;
    private int round = 0;

    /**
     * Constructs a new game instance with two players and initializes the game board.
     *
     * @param playerOne The first player in the game.
     * @param playerTwo The second player in the game.
     */
    public Game(Player playerOne, Player playerTwo) {
        this.playerOne = playerOne;
        this.playerTwo = playerTwo;
        board = new Board();
    }

    /**
     * If positions are valid moves a piece from one position to another on the board otherwise does nothing
     *
     * @param oldPosition The starting position of the piece to be moved.
     * @param newPosition The target position where the piece should be moved.
     */
    @Override
    public void move(Position oldPosition, Position newPosition) {
        Piece pieceOldPosition = board.getPiece(oldPosition);
        if (pieceOldPosition != null){
            board.putPieceOnBoard(newPosition, pieceOldPosition);
        }
    }
    /**
     * Determines the color of the player whose turn it is based on the round number.
     * @return WHITE if the round number is even, otherwise Color.BLACK.
     */
    private Color getColorTurn() {
        return round % 2 == 0 ? Color.WHITE : Color.BLACK;
    }

    /**
     * Gets the current player whose turn it is to move.
     *
     * @return The player who is currently allowed to make a move.
     */
    public final Player getCurrentPlayer() {
        return playerOne.color() == getColorTurn() ? playerOne : playerTwo;
    }

    public final Player getPlayerOne() {
        return playerOne;
    }

    public final Player getPlayerTwo() {
        return playerTwo;
    }

    public final Board getBoard() {
        return board;
    }
    public final StateOfGame getStateOfGame() {
        return stateOfGame;
    }
    public final void setStateOfGame(StateOfGame stateOfGame) {
        this.stateOfGame = stateOfGame;
    }


}
