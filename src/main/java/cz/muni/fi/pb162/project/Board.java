package cz.muni.fi.pb162.project;

import java.util.concurrent.atomic.AtomicLong;

/**
 * @author Matej Šištík
 * This class represents chessboard which is always square
 * The size is set during the construction
 * The board consists of a two-dimensional array of pieces. Initially, the board is empty
 */
public class Board {
    private final Piece[][] pieces;
    private static final int DEFAULT_SIZE = 8;

    /**
     * Constructs a square board with the specified size
     * @param size is size of the board (number of lines and columns)
     */
    public Board(int size) {
        pieces = new Piece[size][size];
    }
    public Board(){ pieces = new Piece[DEFAULT_SIZE][DEFAULT_SIZE];}
    /**
     * The inRange method checks whether positions are inbounds
     * @param position the position to check
     * @return true if position is within bounds otherwise returns false
     */
    public boolean inRange(Position position) {
        return position.line() >= 0 && position.line() < getSize()
                && position.column() >= 0 && position.column() < getSize();
    }

    /**
     * The isEmpty method checks whether given position on board is empty (doesn't contain any piece)
     * @param position the position the check
     * @return true if position is empty or if position is outside the bounds otherwise returns false
     */
    public boolean isEmpty(Position position) {
        if (inRange(position)) {
            return pieces[position.line()][position.column()] == null;
        }
        return true;
    }

    public Position findCoordinatesOfPieceById(long id)
    {
        for (int i = 0; i < pieces.length; i++) {
            for (int j = 0; j < pieces[i].length; j++) {
                Position curPos = new Position(j, i);
                Piece curPiece = getPiece(curPos);
                if(curPiece != null && curPiece.getId() == id)
                {
                    return curPos;
                }

            }
        }
        return null;
    }
    /**
     * The method that returns piece at given position
     * @param position the position of piece to be returned
     * @return returns piece at given position if position contains piece
     * if the positions is outside the bounds or the position is empty returns null
     */
    public Piece getPiece(Position position) {
        if(inRange(position) && !isEmpty(position)) {
            return pieces[position.line()][position.column()];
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
            pieces[position.line()][position.column()] = piece;
        }
    }

    public int getSize() {
        return pieces.length;
    }

}
