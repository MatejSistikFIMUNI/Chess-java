package cz.muni.fi.pb162.project;

import java.util.concurrent.atomic.AtomicLong;

/**
 * Piece class that represents a generic piece of a game
 * @author Matej Šištík
 * Every piece has a unique id
 */
public class Piece {
    private static final AtomicLong ID_GEN = new AtomicLong();
    private final PieceType pieceType;
    private final Color color;
    private final long id;

    /**
     * Constructs a new piece with a specified color and piece type.
     * Each piece is assigned a unique ID when created
     * @param color The color of the piece (WHITE or BLACK).
     * @param pieceType The type of the piece (e.g., KING, QUEEN, etc.).
     */
    public Piece(Color color, PieceType pieceType) {
        this.id = ID_GEN.getAndIncrement();
        this.color = color;
        this.pieceType = pieceType;
    }
    public Color getColor(){
        return color;
    }
    public PieceType getPieceType() {
        return pieceType;
    }
    public long getId() {
        return id;
    }

}
