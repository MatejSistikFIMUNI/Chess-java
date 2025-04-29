package cz.muni.fi.pb162.project;

import java.util.*;
import java.util.stream.Collectors;

/**
 * @author Matej Šištík
 * Represents a tournament that tracks the history of games and allows querying of game data.
 */
public class Tournament {
    private final Map<Game, Collection<Board>> gamesHistory = new HashMap<>();

    /**
     * Stores the current state of the board for a given game.
     * If the game is not already in the history, it initializes a new entry.
     *
     * @param game the game whose board state is to be stored
     */
    public void storeGameState(Game game) {
        gamesHistory.putIfAbsent(game, new ArrayList<>());
        gamesHistory.get(game).add(game.getBoard().makeClone());
    }

    /**
     * Retrieves the history of board states for a given game.
     * @param game the game whose board history is to be retrieved
     * @return an unmodifiable collection of board states for the specified game
     */
    public Collection<Board> getGameHistory(Game game) {
        return Collections.unmodifiableCollection(gamesHistory.getOrDefault(game, Collections.emptyList()));
    }

    /**
     * Finds all games in the tournament that involve a player with the specified name.
     *
     * @param name the name of the player to search for
     * @return a collection of games involving the specified player
     */
    // I already implemented this part using streams in previous iteration (iteration-07)
    public Collection<Game> findGamesOfPlayer(String name) {
        return gamesHistory.keySet().stream()
                .filter(game -> game.getPlayerOne().name().equals(name) || game.getPlayerTwo().name().equals(name))
                .collect(Collectors.toSet());
    }
}
