package cz.muni.fi.pb162.project;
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

}
