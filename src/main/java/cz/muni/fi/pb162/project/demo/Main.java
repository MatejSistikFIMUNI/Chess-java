package cz.muni.fi.pb162.project.demo;

import cz.muni.fi.pb162.project.*;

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
        System.out.println(PieceType.KING.toString().substring(0,1));
        Player player1 = new Player("Mat", Color.WHITE);
        Player player2 = new Player("Pat", player1.color().getOppositeColor());
        Board board = new Board();
    }

}
