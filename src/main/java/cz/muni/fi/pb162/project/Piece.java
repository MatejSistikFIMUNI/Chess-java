package cz.muni.fi.pb162.project;

import java.util.concurrent.atomic.AtomicLong;

/**
 * Piece class that represents a generic piece of a game
 * @author Matej Šištík
 * Later, specific types, e.g., king or knight will be created
 */
public class Piece {
    private static final AtomicLong idGen = new AtomicLong();
    private final PieceType pieceType;
    private final Color color;
    private final long id;
    public Piece(Color color, PieceType pieceType)
    {
        id = idGen.getAndIncrement();
        this.color = color;
        this.pieceType = pieceType;
    }
    public Color getColor(){
        return color;
    }
    public PieceType getPieceType()
    {
        return pieceType;
    }
    public long getId()
    {
        return id;
    }

}
