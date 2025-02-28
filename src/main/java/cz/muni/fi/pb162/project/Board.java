package cz.muni.fi.pb162.project;

/**
 * @author Matej Šištík
 * This class represents chessboard which is always square
 * The size is set during the construction
 * The board consists of a two-dimensional array of pieces. Initially, the board is empty
 */
public class Board {
    /**
     * Two-dimensional array containing pieces on Position
     * The length is set during the construction
     */
    private final Piece[][] pieces;

    /**
     * Constructs a square board with the specified size
     * @param size is size of the board (number of lines and columns)
     */
    public Board(int size) {
        pieces = new Piece[size][size];
    }
    public int getSize() {
        return pieces.length;
    }

    /**
     * The inRange method checks whether positions are inbounds
     * @param position the position to check
     * @return true if position is within bounds otherwise returns false
     */
    public boolean inRange(Position position) {
        return position.getLine() >= 0 && position.getLine() < getSize()
                && position.getColumn() >= 0 && position.getColumn() < getSize();
    }

    /**
     * The isEmpty method checks whether given position on board is empty (doesn't contain any piece)
     * @param position the position the check
     * @return true if position is empty or if position is outside the bounds otherwise returns false
     */
    public boolean isEmpty(Position position) {
        if (inRange(position)) {
            return pieces[position.getLine()][position.getColumn()] == null;
        }
        return true;
    }

    /**
     * The method that returns piece at given position
     * @param position the position of piece to be returned
     * @return returns piece at given position if position contains piece
     * if the positions is outside the bounds or the position is empty returns null
     */
    public Piece getPiece(Position position) {
        if(inRange(position) && !isEmpty(position)) {
            return pieces[position.getLine()][position.getColumn()];
        }
        return null;
    }

    /**
     * Places given piece on given position
     * If hte position is occupied the original piece is replaced
     * @param position the position on board where piece should be placed
     * @param piece is piece to be placed on given position
     */
    public void putPieceOnBoard(Position position, Piece piece) {
        if (inRange(position)) {
            pieces[position.getLine()][position.getColumn()] = piece;
        }
    }

}
