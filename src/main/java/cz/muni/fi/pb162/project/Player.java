package cz.muni.fi.pb162.project;

/**
 * Represents a player in a desktop game.
 * Each player has a name and an associated color (WHITE or BLACK).
 * @param name  The name of the player.
 * @param color The color assigned to the player (WHITE or BLACK).
 * @author Matej Šištík
 */
public record Player(String name, Color color) {
    /**
     * Returns a string representation of the player in the format "name-color".
     * @return A string containing the player's name and color, separated by a hyphen.
     */
    @Override
    public String toString() {
        return name + "-" + color;
    }

}
