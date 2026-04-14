package cz.muni.fi.pb162.project;

import cz.muni.fi.pb162.project.moves.Move;
import cz.muni.fi.pb162.project.moves.*;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

/**
 * Represents a generic piece of a game.
 * Each piece has a unique ID and specific attributes such as color and type.
 * Implements the Prototype pattern for cloning functionality.
 *
 * @author Matej Šištík
 */
public class Piece implements Prototype<Piece> {
    private static final AtomicLong ID_GEN = new AtomicLong();
    private final PieceType pieceType;
    private final Color color;
    private final long id;
    private final List<Move> movementsStrategies;

    /**
     * Constructs a new piece with a specified color and piece type.
     * Each piece is assigned a unique ID when created
     * @param color The color of the piece (WHITE or BLACK).
     * @param pieceType The type of the piece (e.g., KING, QUEEN, etc.).
     */

    public Piece(Color color, PieceType pieceType) {
        this.color = Objects.requireNonNull(color, "color cannot be null");
        this.pieceType = Objects.requireNonNull(pieceType, "pieceType cannot be null");
        this.id = ID_GEN.getAndIncrement();
        this.movementsStrategies = switch (pieceType) {
            case KING -> List.of(new Straight(1), new Diagonal(1));
            case QUEEN -> List.of(new Straight(), new Diagonal());
            case BISHOP -> List.of(new Diagonal());
            case ROOK -> List.of(new Straight());
            case KNIGHT -> List.of(new Knight());
            case PAWN -> List.of(new Pawn());
            case DRAUGHTS_KING -> List.of(new Diagonal(1), new Jump());
            case DRAUGHTS_MAN -> List.of(new Diagonal(1, true), new Jump(true));
        };
    }


    /**
     * Copy constructor that creates a new piece based on an existing one.
     * The new piece receives a unique ID.
     *
     * @param copy The piece to be copied.
     */
    public Piece(Piece copy) {
        this(copy.color,copy.pieceType);
    }

    public final Color getColor(){
        return color;
    }
    public final PieceType getPieceType() {
        return pieceType;
    }
    public final long getId() {
        return id;
    }
    public List<Move> getMovementStrategies() {

        return new ArrayList<>(movementsStrategies);
    }

    /*
    public Set<Position> getAllPossibleMoves(Game game) {
        Set<Position> possiblePositions = new HashSet<>();
        Position piecePosition= game.getBoard().findCoordinatesOfPieceById(id);
        for (Move move: getMovementStrategies()){
            possiblePositions.addAll(move.getAllowedMoves(game, piecePosition));
        }
        return possiblePositions;
    }
    */
    /**
     * Retrieves all possible moves for the current piece based on its movement strategies.
     * The method calculates the possible positions the piece can move to, considering the game state.
     *
     * @param game The current game instance, which provides the board and game state.
     * @return A set of positions representing all valid moves for the piece.
     */
    public Set<Position> getAllPossibleMoves(Game game) {
        Position piecePosition = game.getBoard().findCoordinatesOfPieceById(id);
        return getMovementStrategies().stream()
                .flatMap(move -> move.getAllowedMoves(game, piecePosition).stream())
                .collect(Collectors.toSet());
    }
    /**
     * Returns a string representation of the piece.
     * The representation is based on the Unicode character of the piece type and color.
     * @return A string representing the piece using its Unicode symbol.
     */
    @Override
    public String toString() {
        return String.valueOf((char) Integer.parseInt(pieceType.ordinal() >= PieceType.DRAUGHTS_MAN.ordinal()
                ? "26C" + (char) (color.ordinal() + pieceType.ordinal() - PieceType.DRAUGHTS_MAN.ordinal()) :
                "265" + (char) (color.ordinal() * 13 + pieceType.ordinal() + 52), 16));
    }
    /**
     * Creates a clone of the current piece.
     *
     * @return A new piece instance with the same attributes but a unique ID.
     */
    @Override
    public Piece makeClone() {
        return new Piece(this);
    }
    @Override
    public boolean equals(Object o){
        if (this == o){
            return true;
        }
        if(this.getClass() != o.getClass()){
            return false;
        }
        Piece that = (Piece) o;
        return this.getPieceType() == that.getPieceType() && this.color == that.color;
    }

    @Override
    public int hashCode() {
        return Objects.hash(pieceType, color);
    }
}
