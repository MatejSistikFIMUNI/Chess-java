package cz.muni.fi.pb162.project;

/**
 * this class represents player in desktop game
 * @author Matej Šištík
 * Each player has a name which is assigned when the player is created and never changes
 */
public record Player(String name, Color color) {
    @Override
    public String toString()
    {
        return name + "-" + color;
    }

}
