package cz.muni.fi.pb162.project.demo;

import cz.muni.fi.pb162.project.*;

import java.io.IOException;

/**
 * Class for running main method.
 *
 * @author Alzbeta Strompova
 */
public class Main {


    /**
     * Runs the code.
     *
     * @param args command line arguments, will be ignored.
     */
    public static void main(String[] args) {
        Player player1 = new Player("Mat", Color.WHITE);
        Player player2 = new Player("Pat", player1.color().getOppositeColor());
        Game chess = new Chess(player1, player2);
        Game draughts = new Draughts(player1, player2);
        System.out.println(chess.getBoard().toString());
        System.out.println(draughts.getBoard().toString());
        var game = new Chess.Builder()
                .addPlayer(new Player("Mat", Color.WHITE))
                .addPlayer(new Player("Pat", Color.BLACK))
                .addPieceToBoard(new Position('e', 1), new Piece(Color.WHITE, PieceType.KING))
                .build();
        try {
            game.writeJson(System.out, game);
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

}
