package cz.muni.fi.pb162.project;

import cz.muni.fi.pb162.project.exceptions.MissingPlayerException;

import java.util.Arrays;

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

    /*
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
    */
    /**
     * Updates the status of the game based on the presence of kings on the board.
     * If there are two kings, the game is still in progress. If only one king remains,
     * the game ends with the victory of the player whose king is still on the board.
     */
    @Override
    protected void updateStatus(){
        Piece[] kings = Arrays.stream(getBoard().getAllPiecesFromBoard())
                .filter(piece -> piece.getPieceType() == PieceType.KING)
                .toArray(Piece[]::new);
        if (kings.length > 0 && kings.length < 3) {
            setStateOfGame(kings.length == 2 ? StateOfGame.PLAYING : kings[0].getColor() == Color.WHITE ?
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
     * @author Matej Šištík
     * Concrete builder class for creating a Chess game.
     * This builder allows for the configuration and instantiation
     * of a Chess game with the specified players and board.
     */
    public static class Builder extends GameBuilder<Chess> {
        /**
         * Builds and returns a Chess game instance.
         * Ensures that both players are specified before creating the game.
         *
         * @return a new Chess game with the configured players and board
         * @throws MissingPlayerException if one or both players are not specified
         */
        @Override
        public Chess build() {
            if (getPlayerTwo() == null) {
                throw new MissingPlayerException(getPlayerOne() == null ? "No player specified" : "Player two missing");
            }
            return new Chess(getPlayerOne(), getPlayerTwo(), getBoard());
        }
    }

}
