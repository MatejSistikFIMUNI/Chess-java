package cz.muni.fi.pb162.project;

/**
 * Represents the two colors: WHITE and BLACK
 * This enum also provides a method to retrieve the opposite color.
 *
 * @author Matej Šištík
 */
public enum Color {
    WHITE, BLACK;
    /**
     * Returns the opposite color
     * WHITE → BLACK, BLACK → WHITE
     * @return the opposite color
     */
    public Color getOppositeColor() {
        return this == WHITE ? BLACK : WHITE;
    }

}
