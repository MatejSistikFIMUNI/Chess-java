package cz.muni.fi.pb162.project;

/**
 * @author Matej Šištík
 * Represents a position that captures and converges two types of value pairs
 * A position can be represented in two ways:
 *  As a combination of a letter and a number (e.g., "a1", "b6")
 *  The letter represents the column and the number represents the line
 *  As indices from 0 for both column and line
 */
public record Position(int column, int line) {
    private static final int VALUE_OF_A = 97;
    /**
     * Overloaded constructor that takes the column as a letter and line as an integer
     * which are converted into real two-dimensional positions in array
     * @param column char starting from 'a'
     * @param line integer starting from 1
     */
    public Position(char column, int line) {
        this(column - VALUE_OF_A, line - 1);
    }
    /**
     * method that converts positions into human-readable format
     * char starting from character a representing column
     * number starting from 1 representing line
     * @return human-readable format of position
     */
    public Position add(Position position)
    {
        return new Position(column + position.column(), line + position.line());
    }
    @Override
    public String toString() {
        return (char)(column + VALUE_OF_A) + String.valueOf(line + 1);
    }

}
