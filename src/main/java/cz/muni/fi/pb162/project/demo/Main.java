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
        Chess chess = new Chess(new Player("Mat", Color.WHITE), new Player("Pat", Color.BLACK));
        while (true) {
            try {
                System.out.println(chess.getBoard().toString());
                System.out.println(chess.getCurrentPlayer().toString() + " is on turn [old pos] [new pos]:");
                chess.play();
            } catch (Exception e) {
                System.err.println(e.getMessage());
            }
        }
    }
}
