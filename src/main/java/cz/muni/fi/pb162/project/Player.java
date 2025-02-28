package cz.muni.fi.pb162.project;

/**
 * this class represents player in desktop game
 * @author Matej Šištík
 * Each player has a name which is assigned when the player is created and never changes
 */
public class Player {
    /**
     * Attribute containing the name of player which could be accessed by getter
     * The Attribute is set in instantiation and cannot be changed
     */
    private final String name;

    /**
     * Constructs a player with a name
     * @param name of player, cannot be changed later on
     */
    public Player(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

}
