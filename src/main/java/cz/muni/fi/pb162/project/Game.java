package cz.muni.fi.pb162.project;

import java.util.Objects;
import java.util.Scanner;

/**
 * Represents a general game implementation that follows the Playable interface.
 * This class manages players, game state, and board setup.
 * It also provides logic for determining turns and making moves.
 *
 * @author Matej Šištík
 */
public abstract class Game implements Playable {
    private static final Scanner SCANNER = new Scanner(System.in);
    private final Player playerOne;
    private final Player playerTwo;
    private Board board;
    private StateOfGame stateOfGame = StateOfGame.PLAYING;
    private int round = 0;

    /**
     * Constructs a new game instance with two players and initializes the game board.
     *
     * @param playerOne The first player in the game.
     * @param playerTwo The second player in the game.
     */
    public Game(Player playerOne, Player playerTwo) {
        this(playerOne, playerTwo, new Board());
    }
    protected Game(Player playerOne, Player playerTwo, Board board){
        this.playerOne = playerOne;
        this.playerTwo = playerTwo;
        this.board = board;
    }
    protected abstract void updateStatus();

    protected final void promotion(PieceType toBePromoted, PieceType promotion, Position piecePosition) {
        Piece piece = getBoard().getPiece(piecePosition);
        if(piece != null && piece.getPieceType() == toBePromoted &&
                (7 - piece.getColor().ordinal() * 7 == piecePosition.line())) {
            getBoard().putPieceOnBoard(piecePosition, new Piece(piece.getColor(), promotion));
        }
    }
    private boolean validateMove(Color currentPlayerColor, Piece oldPosPiece, Piece newPosPiece){
        return oldPosPiece != null && currentPlayerColor == oldPosPiece.getColor()
                && (newPosPiece == null || newPosPiece.getColor() != currentPlayerColor);
    }
    private Position getInputFromPlayer() {
        var position = SCANNER.next().trim();
        char column = position.charAt(0);
        int line = Integer.parseInt(String.valueOf(position.charAt(1)));
        return new Position(column, line);
    }
    @Override
    public void play() {
        while (getStateOfGame() == StateOfGame.PLAYING){
            Player playerOnTurn = getCurrentPlayer();
            Position oldPosition = getInputFromPlayer();
            Position newPosition = getInputFromPlayer();
            if (validateMove(playerOnTurn.color(), board.getPiece(oldPosition), board.getPiece(newPosition))) {
                move(oldPosition, newPosition);
                round++;
            }
            updateStatus();
        }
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
            board.putPieceOnBoard(oldPosition, null);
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
    public final void setBoard(Board board){
        this.board = board;
    }
    public final StateOfGame getStateOfGame() {
        return stateOfGame;
    }
    public final void setStateOfGame(StateOfGame stateOfGame) {
        this.stateOfGame = stateOfGame;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o){
            return true;
        }
        if (!(o instanceof Game that)) {
            return false;
        }
        return Objects.equals(playerOne, that.playerOne) && Objects.equals(playerTwo, that.playerTwo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(playerOne, playerTwo);
    }
}
