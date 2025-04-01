package cz.muni.fi.pb162.project;
/**
 * Represents a chess game, extending the base Game class.
 * This class initializes a standard chessboard with the initial
 * setup of pieces for both players.
 *
 * @author Matej Šištík
 */
public class Chess extends Game{
    /**
     * Constructs a Chess game with two players.
     *
     * @param playerOne The first player, typically playing as white.
     * @param playerTwo The second player, typically playing as black.
     */
    public Chess(Player playerOne, Player playerTwo) {
        super(playerOne, playerTwo);
        setInitialSet();
    }

    private Chess(Player playerOne, Player playerTwo, Board board){
        super(playerOne, playerTwo, board);
    }

    /**
     *
     */
    @Override
    protected void updateStatus() {
        Piece[] piecesOnBoard = getBoard().getAllPiecesFromBoard();
        Piece foundKing = null;
        for(Piece piece: piecesOnBoard){
            if(piece.getPieceType() == PieceType.KING){
                if(foundKing != null){
                    setStateOfGame(StateOfGame.PLAYING);
                    return;
                }
                foundKing = piece;
            }
        }
        if(foundKing != null) {
            setStateOfGame(foundKing.getColor() == Color.WHITE ?
                    StateOfGame.WHITE_PLAYER_WIN : StateOfGame.BLACK_PLAYER_WIN);
        }

    }

    /**
     * Initializes the chessboard by placing all pieces in their
     * starting positions according to standard chess rules.
     */
    private void setInitialSet() {
        getBoard().putPieceOnBoard(new Position('e', 1), new Piece(Color.WHITE, PieceType.KING));
        getBoard().putPieceOnBoard(new Position('d', 1), new Piece(Color.WHITE, PieceType.QUEEN));
        getBoard().putPieceOnBoard(new Position('a', 1), new Piece(Color.WHITE, PieceType.ROOK));
        getBoard().putPieceOnBoard(new Position('h', 1), new Piece(Color.WHITE, PieceType.ROOK));
        getBoard().putPieceOnBoard(new Position('b', 1), new Piece(Color.WHITE, PieceType.KNIGHT));
        getBoard().putPieceOnBoard(new Position('g', 1), new Piece(Color.WHITE, PieceType.KNIGHT));
        getBoard().putPieceOnBoard(new Position('c', 1), new Piece(Color.WHITE, PieceType.BISHOP));
        getBoard().putPieceOnBoard(new Position('f', 1), new Piece(Color.WHITE, PieceType.BISHOP));

        getBoard().putPieceOnBoard(new Position('e', 8), new Piece(Color.BLACK, PieceType.KING));
        getBoard().putPieceOnBoard(new Position('d', 8), new Piece(Color.BLACK, PieceType.QUEEN));
        getBoard().putPieceOnBoard(new Position('a', 8), new Piece(Color.BLACK, PieceType.ROOK));
        getBoard().putPieceOnBoard(new Position('h', 8), new Piece(Color.BLACK, PieceType.ROOK));
        getBoard().putPieceOnBoard(new Position('b', 8), new Piece(Color.BLACK, PieceType.KNIGHT));
        getBoard().putPieceOnBoard(new Position('g', 8), new Piece(Color.BLACK, PieceType.KNIGHT));
        getBoard().putPieceOnBoard(new Position('c', 8), new Piece(Color.BLACK, PieceType.BISHOP));
        getBoard().putPieceOnBoard(new Position('f', 8), new Piece(Color.BLACK, PieceType.BISHOP));

        for (int i = 0; i < getBoard().getSize(); i++) {
            getBoard().putPieceOnBoard(new Position(i, 1), new Piece(Color.WHITE, PieceType.PAWN));
            getBoard().putPieceOnBoard(new Position(i, 6), new Piece(Color.BLACK, PieceType.PAWN));
        }
    }

    @Override
    public void move(Position oldPosition, Position newPosition) {
        super.move(oldPosition, newPosition);
        promotion(PieceType.PAWN, PieceType.QUEEN, newPosition);
    }
    /**
     * Concrete builder class for creating a Chess game.
     * @author Matej Šištík
     */
    public static class Builder extends GameBuilder<Chess>{
        /**
         * Builds and returns a Chess game instance.
         * @return a new Chess game with the configured players and board.
         */
        @Override
        public Chess build() {
            return new Chess(getPlayerOne(), getPlayerTwo(), getBoard());
        }
    }

}
