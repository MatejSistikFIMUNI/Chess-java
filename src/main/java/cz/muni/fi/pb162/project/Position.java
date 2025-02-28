package cz.muni.fi.pb162.project;

/**
 * @author Matej Šištík
 * Represents a position that captures and converges two types of value pairs
 * A position can be represented in two ways:
 *  As a combination of a letter and a number (e.g., "a1", "b6")
 *  The letter represents the column and the number represents the line
 *  As indices from 0 for both column and line
 */
public class Position {
    /**
     * Attributes containing position
     * the values are stored as integer indices that access line and column of position on board
     */
    private int line, column;

    /**
     * Constructor that takes a column and a line as real positions
     * @param column integer starting from 0 representing column
     * @param line integer starting from 0 representing line
     */
    public Position(int column, int line) {
        this.line = line;
        this.column = column;
    }

    /**
     * Overloaded constructor that takes the column as a letter and line as an integer
     * which are converted into real two-dimensional positions in array
     * @param column char starting from 'a'
     * @param line integer starting from 1
     */
    public Position(char column, int line) {
        this(column - 97, line - 1);
    }

    public int getLine() {
        return line;
    }
    public int getColumn() {
        return column;
    }

    /**
     * method that converts positions into human-readable format
     * char starting from character a representing column
     * number starting from 1 representing line
     * @return human-readable format of position
     */
    @Override
    public String toString() {
        return (char)(column + 97) + "" + (line + 1);
    }

}
