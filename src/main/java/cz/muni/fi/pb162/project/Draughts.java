package cz.muni.fi.pb162.project;

import cz.muni.fi.pb162.project.exceptions.MissingPlayerException;

/**
 * Represents a Draughts game, extending the base Game class.
 * This class initializes a standard chessboard with the initial
 * setup of pieces for both players.
 *
 * @author Matej Šištík
 */
public class Draughts extends Game{
    /**
     * Constructs a Draughts game with two players.
     *
     * @param playerOne The first player, typically playing as white.
     * @param playerTwo The second player, typically playing as black.
     */
    public Draughts(Player playerOne, Player playerTwo){
        super(playerOne, playerTwo);
        setInitialSet();
    }
    private Draughts(Player playerOne, Player playerTwo, Board board){
        super(playerOne, playerTwo, board);
    }
    @Override
    protected void updateStatus() {
        Piece[] piecesOnBoard = getBoard().getAllPiecesFromBoard();
        if (piecesOnBoard.length == 0){
            return;
        }
        Color firstPieceColor = piecesOnBoard[0].getColor();
        for (Piece piece : piecesOnBoard) {
            if(piece.getColor() != firstPieceColor){
                setStateOfGame(StateOfGame.PLAYING);
                return;
            }
        }
        setStateOfGame(firstPieceColor == Color.WHITE ? StateOfGame.WHITE_PLAYER_WIN : StateOfGame.BLACK_PLAYER_WIN);
    }
    @Override
    public void move(Position oldPosition, Position newPosition){
        super.move(oldPosition, newPosition);
        promotion(PieceType.DRAUGHTS_MAN, PieceType.DRAUGHTS_KING, newPosition);


    }
    /**
     * Initializes the board by placing all pieces in their
     * starting positions according to standard chess rules.
     */
    private void setInitialSet() {
        for (int i = 0; i < getBoard().getSize(); i += 2) {
            getBoard().putPieceOnBoard(new Position(i, 0), new Piece(Color.WHITE, PieceType.DRAUGHTS_MAN));
            getBoard().putPieceOnBoard(new Position(i, 2), new Piece(Color.WHITE, PieceType.DRAUGHTS_MAN));
            getBoard().putPieceOnBoard(new Position(i, 6), new Piece(Color.BLACK, PieceType.DRAUGHTS_MAN));
        }
        for (int i = 1; i < getBoard().getSize(); i += 2) {
            getBoard().putPieceOnBoard(new Position(i, 1), new Piece(Color.WHITE, PieceType.DRAUGHTS_MAN));
            getBoard().putPieceOnBoard(new Position(i, 5), new Piece(Color.BLACK, PieceType.DRAUGHTS_MAN));
            getBoard().putPieceOnBoard(new Position(i, 7), new Piece(Color.BLACK, PieceType.DRAUGHTS_MAN));
        }
    }
    /**
     * Concrete builder class for creating a Draughts game.
     * This builder allows for the configuration and instantiation
     * of a Draughts game with the specified players and board.
     * @author Matej Šištík
     */
    public static class Builder extends GameBuilder<Draughts> {
        /**
         * Builds and returns a Draughts game instance.
         * Ensures that both players are specified before creating the game.
         * @return a new Draughts game with the configured players and board
         * @throws MissingPlayerException if one or both players are not specified
         */
        @Override
        public Draughts build() {
            if (getPlayerTwo() == null) {
                throw new MissingPlayerException(getPlayerOne() == null ? "No player specified" : "Player two missing");
            }
            return new Draughts(getPlayerOne(), getPlayerTwo(), getBoard());
        }
    }

}
