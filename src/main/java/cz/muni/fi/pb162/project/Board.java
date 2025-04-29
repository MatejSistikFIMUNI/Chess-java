package cz.muni.fi.pb162.project;

import java.util.*;

/**
 * @author Matej Šištík
 * This class represents chessboard which is always square
 * The size is set during the construction
 * The board consists of a two-dimensional array of pieces. Initially, the board is empty
 */
public class Board implements Prototype<Board> {
    /**
     * Default value for normal game of chess
     */
    private static final String HEADER = "    A   B   C   D   E   F   G   H ";
    private static final String LINE = "  --------------------------------";
    private static final String SEPARATOR = "|";
    private static final int DEFAULT_SIZE = 8;
    private static final int ROWS_FILLED_AT_START = 4;
    private final Piece[][] pieces;
    /**
     * Constructs a square board with the specified size
     * @param size is size of the board (number of lines and columns)
     */
    public Board(int size) {
        pieces = new Piece[size][size];
    }

    /**
     * overloaded constructor to create board with DEFAULT_SIZE
     */
    public Board(){
        this(DEFAULT_SIZE);
    }

    /**
     * Private constructor used for creating a copy of the board.
     * @param pieces the two-dimensional array of pieces to copy
     */
    private Board(Piece[][] pieces) {
        this.pieces = pieces;
    }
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
    /**
     * Retrieves all the pieces currently present on the board.
     * This method iterates through all the positions on the board and collects
     * all non-null pieces into an array.
     * @return an array containing all the pieces currently on the board.
     */
    /*
    protected Piece[] getAllPiecesFromBoard() {
        List<Piece> piecesOnBoard = new ArrayList<>(getSize() * ROWS_FILLED_AT_START);
        for (int i = 0; i < getSize(); i++) {
            for (int j = 0; j < getSize(); j++) {
                Piece piece = getPiece(new Position(j, i));
                if(piece != null) {
                    piecesOnBoard.add(piece);
                }
            }
        }
        return piecesOnBoard.toArray(new Piece[0]);
    }*/
    /**
     * Retrieves all the pieces currently present on the board.
     * This method uses streams to iterate through all the rows and columns
     * of the board, filtering out null values and collecting the non-null
     * pieces into an array.
     * @return an array containing all the pieces currently on the board
     */
    protected Piece[] getAllPiecesFromBoard(){
        return Arrays.stream(pieces).flatMap(row -> Arrays.stream(row).filter(Objects::nonNull)).toArray(Piece[]::new);
    }
    /**
     * Removes the specified pieces from the board.
     * Iterates over the board to find and remove the pieces specified in the set.
     * @param toRemove the set of pieces to be removed from the board
     * @return a set of positions where the pieces were removed from
     */
    public Set<Position> removePieces(Set<Piece> toRemove) {
        Set<Position> removed = new HashSet<>();
        if (toRemove == null || toRemove.isEmpty()) {
            return removed;
        }
        for (int i = 0; i < getSize(); i++) {
            for (int j = 0; j < getSize(); j++) {
                Position curPos = new Position(j, i);
                Piece curPiece = getPiece(curPos);
                if (curPiece != null && toRemove.contains(curPiece)) {
                    putPieceOnBoard(curPos, null);
                    removed.add(curPos);
                }
            }
        }
        return removed;
    }
    /**
     * method that finds piece on board with given unique id
     * @param id is unique id of piece that may be on the board
     * @return position of piece with given id if piece with given id is not on board returns null
     */
    public Position findCoordinatesOfPieceById(long id) {
        for (int i = 0; i < pieces.length; i++) {
            for (int j = 0; j < pieces[i].length; j++) {
                Position curPos = new Position(j, i);
                Piece curPiece = getPiece(curPos);
                if(curPiece != null && curPiece.getId() == id) {
                    return curPos;
                }
            }
        }
        return null;
    }
    /**
     * Adds all occupied positions on the board to the provided sorted set.
     * Iterates through the board and checks for non-null pieces, adding their positions to the set.
     * @param positions the sorted set to which occupied positions will be added
     */
    protected void addOccupiedPositions(SortedSet<Position> positions) {
        for (int i = 0; i < getSize(); i++) {
            for (int j = 0; j < getSize(); j++) {
                Position pos = new Position(i, j);
                if (getPiece(pos) != null) {
                    positions.add(pos);
                }
            }
        }
    }

    /**
     * Retrieves all occupied positions on the board in reverse order using a custom comparator.
     * @return a sorted set of occupied positions in reverse order
     */
    public SortedSet<Position> getOccupiedPositionsA() {
        SortedSet<Position> sortedSet = new TreeSet<>(new PositionInverseComparator());
        addOccupiedPositions(sortedSet);
        return sortedSet;
    }

    /**
     * Retrieves all occupied positions on the board in reverse order using an anonymous comparator.
     * @return a sorted set of occupied positions in reverse order
     */
    public SortedSet<Position> getOccupiedPositionsB() {
        SortedSet<Position> sortedSet = new TreeSet<>(new Comparator<>() {
            @Override
            public int compare(Position p1, Position p2) {
                return p2.compareTo(p1); // inverse of natural order
            }
        });
        addOccupiedPositions(sortedSet);
        return sortedSet;
    }

    /**
     * Retrieves all occupied positions on the board in reverse order using a lambda expression.
     * @return a sorted set of occupied positions in reverse order
     */
    public SortedSet<Position> getOccupiedPositionsC() {
        SortedSet<Position> sortedSet = new TreeSet<>((p1, p2) -> p2.compareTo(p1));
        addOccupiedPositions(sortedSet);
        return sortedSet;
    }

    /**
     * Retrieves all occupied positions on the board in reverse order using the Comparator.reverseOrder method.
     * @return a sorted set of occupied positions in reverse order
     */
    public SortedSet<Position> getOccupiedPositionsD() {
        SortedSet<Position> sortedSet = new TreeSet<>(Comparator.reverseOrder());
        addOccupiedPositions(sortedSet);
        return sortedSet;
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
     * If the position is occupied the original piece is replaced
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

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(HEADER).append(System.lineSeparator());
        for (int i = getSize() - 1; i >= 0; i--) {
            sb.append(LINE).append(System.lineSeparator());
            sb.append(i + 1).append(" ");
            for (int j = 0; j < getSize(); j++) {
                Piece piece = getPiece(new Position(j, i));
                sb.append(SEPARATOR + ' ').append(piece != null ? piece.toString() : ' ').append(" ");
            }
            sb.append(SEPARATOR).append(System.lineSeparator());
        }
        sb.append(LINE);
        return sb.toString();
    }
    @Override
    public boolean equals(Object o) {
        if (this == o){
            return true;
        }
        if(this.getClass() != o.getClass()){
            return false;
        }
        Board that = (Board) o;
        return Arrays.deepEquals(this.pieces, that.pieces);
    }

    @Override
    public int hashCode() {
        return Arrays.deepHashCode(pieces);
    }

    /**
     * Creates a clone of the current board.
     * @return a new board instance with the same pieces
     */
    @Override
    public Board makeClone() {
        return new Board(Arrays.stream(pieces).map(row -> Arrays.copyOf(row, getSize())).toArray(Piece[][]::new));
    }
}
