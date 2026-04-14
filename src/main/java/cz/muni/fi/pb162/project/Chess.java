package cz.muni.fi.pb162.project;

import cz.muni.fi.pb162.project.exceptions.MissingPlayerException;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/**
 * Represents a chess game, extending the base Game class.
 * This class initializes a standard chessboard with the initial
 * setup of pieces for both players.
 *
 * @author Matej Šištík
 */
public class Chess extends Game implements GameWritable{
    /**
     * Constructs a Chess game with two players.
     *
     * @param playerOne The first player, typically playing as white.
     * @param playerTwo The second player, typically playing as black.
     */
    public Chess(Player playerOne, Player playerTwo) {
        super(playerOne, playerTwo);
        setInitialSet();
    }
    /**
     * Constructs a Chess game with two players and a custom board.
     *
     * @param playerOne The first player, typically playing as white.
     * @param playerTwo The second player, typically playing as black.
     * @param board     The custom board to be used for the game.
     */

    public Chess(Player playerOne, Player playerTwo, Board board){
        super(playerOne, playerTwo, board);
    }

    /*
    @Override
    protected void updateStatus() {
        Piece[] piecesOnBoard = getBoard().getAllPiecesFromBoard();
        Piece foundKing = null;
        for(Piece piece: piecesOnBoard){
            if(piece.getPieceType() == PieceType.KING){
                if(foundKing != null){
                    setStateOfGame(StateOfGame.PLAYING);
                    return;
                }
                foundKing = piece;
            }
        }
        if(foundKing != null) {
            setStateOfGame(foundKing.getColor() == Color.WHITE ?
                    StateOfGame.WHITE_PLAYER_WIN : StateOfGame.BLACK_PLAYER_WIN);
        }

    }
    */
    /**
     * Updates the status of the game based on the presence of kings on the board.
     * If there are two kings, the game is still in progress. If only one king remains,
     * the game ends with the victory of the player whose king is still on the board.
     */
    @Override
    protected void updateStatus(){
        Piece[] kings = Arrays.stream(getBoard().getAllPiecesFromBoard())
                .filter(piece -> piece.getPieceType() == PieceType.KING)
                .toArray(Piece[]::new);
        if (kings.length > 0 && kings.length < 3) {
            setStateOfGame(kings.length == 2 ? StateOfGame.PLAYING : kings[0].getColor() == Color.WHITE ?
                    StateOfGame.WHITE_PLAYER_WIN : StateOfGame.BLACK_PLAYER_WIN);
        }
    }


    /**
     * Initializes the chessboard by placing all pieces in their
     * starting positions according to standard chess rules.
     */
    private void setInitialSet() {
        getBoard().putPieceOnBoard(new Position('e', 1), new Piece(Color.WHITE, PieceType.KING));
        getBoard().putPieceOnBoard(new Position('d', 1), new Piece(Color.WHITE, PieceType.QUEEN));
        getBoard().putPieceOnBoard(new Position('a', 1), new Piece(Color.WHITE, PieceType.ROOK));
        getBoard().putPieceOnBoard(new Position('h', 1), new Piece(Color.WHITE, PieceType.ROOK));
        getBoard().putPieceOnBoard(new Position('b', 1), new Piece(Color.WHITE, PieceType.KNIGHT));
        getBoard().putPieceOnBoard(new Position('g', 1), new Piece(Color.WHITE, PieceType.KNIGHT));
        getBoard().putPieceOnBoard(new Position('c', 1), new Piece(Color.WHITE, PieceType.BISHOP));
        getBoard().putPieceOnBoard(new Position('f', 1), new Piece(Color.WHITE, PieceType.BISHOP));

        getBoard().putPieceOnBoard(new Position('e', 8), new Piece(Color.BLACK, PieceType.KING));
        getBoard().putPieceOnBoard(new Position('d', 8), new Piece(Color.BLACK, PieceType.QUEEN));
        getBoard().putPieceOnBoard(new Position('a', 8), new Piece(Color.BLACK, PieceType.ROOK));
        getBoard().putPieceOnBoard(new Position('h', 8), new Piece(Color.BLACK, PieceType.ROOK));
        getBoard().putPieceOnBoard(new Position('b', 8), new Piece(Color.BLACK, PieceType.KNIGHT));
        getBoard().putPieceOnBoard(new Position('g', 8), new Piece(Color.BLACK, PieceType.KNIGHT));
        getBoard().putPieceOnBoard(new Position('c', 8), new Piece(Color.BLACK, PieceType.BISHOP));
        getBoard().putPieceOnBoard(new Position('f', 8), new Piece(Color.BLACK, PieceType.BISHOP));

        for (int i = 0; i < getBoard().getSize(); i++) {
            getBoard().putPieceOnBoard(new Position(i, 1), new Piece(Color.WHITE, PieceType.PAWN));
            getBoard().putPieceOnBoard(new Position(i, 6), new Piece(Color.BLACK, PieceType.PAWN));
        }
    }

    @Override
    public void move(Position oldPosition, Position newPosition) {
        super.move(oldPosition, newPosition);
        promotion(PieceType.PAWN, PieceType.QUEEN, newPosition);
    }

    /**
     * Write data to the output stream.
     *
     * @param os the stream we want to write into.
     * @throws IOException on write error.
     */
    @Override
    public void write(OutputStream os) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(os, StandardCharsets.UTF_8))) {
            writer.write(getPlayerOne().name() + "-" + getPlayerOne().color() + ";" +
                    getPlayerTwo().name() + "-" + getPlayerTwo().color());
            writer.write(System.lineSeparator());
            for (int row = 0; row < getBoard().getSize(); row++) {
                for (int col = 0; col < getBoard().getSize(); col++) {
                    Piece piece = getBoard().getPiece(new Position(col, row));
                    if (piece != null) {
                        writer.write(piece.getPieceType() + "," + piece.getColor());
                    } else {
                        writer.write("_");
                    }
                    if (col < getBoard().getSize() - 1) {
                        writer.write(";");
                    }
                }
                writer.write(System.lineSeparator());
            }
        }

    }

    /**
     * Write data to the output file.
     *
     * @param file the file we want to write into.
     * @throws IOException on write error.
     */
    @Override
    public void write(File file) throws IOException {
        try (FileOutputStream fos = new FileOutputStream(file)) {
            write(fos);
        }

    }

    /**
     * @author Matej Šištík
     * Concrete builder class for creating a Chess game.
     * This builder allows for the configuration and instantiation
     * of a Chess game with the specified players and board.
     */
    public static class Builder extends GameBuilder<Chess> implements GameReadable {

        /**
         * Builds and returns a Chess game instance.
         * Ensures that both players are specified before creating the game.
         *
         * @return a new Chess game with the configured players and board
         * @throws MissingPlayerException if one or both players are not specified
         */
        @Override
        public Chess build() {
            if (getPlayerTwo() == null) {
                throw new MissingPlayerException(getPlayerOne() == null ? "No player specified" : "Player two missing");
            }
            return new Chess(getPlayerOne(), getPlayerTwo(), getBoard());
        }

        /**
         * Read Game data from input stream.
         *
         * @param is input stream.
         * @return the object with info from the data.
         * @throws IOException on read error.
         */
        @Override
        public Builder read(InputStream is) throws IOException {
            return read(is, false);
        }

        /**
         * Read Game data from input stream.
         *
         * @param is        input stream.
         * @param hasHeader is true if the stream has header.
         * @return the object with info from the data.
         * @throws IOException on read error
         */
        @Override
        public Builder read(InputStream is, boolean hasHeader) throws IOException {
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
                String line;

                if (hasHeader) {
                    line = reader.readLine();
                    if (line == null) {
                        throw new IOException("Missing header");
                    }
                    processHeader(line);
                }
                int row = 0;
                while ((line = reader.readLine()) != null) {
                    processBoardLine(line, row);
                    row++;
                }
                if (row != getBoard().getSize()) {
                    throw new IOException("Invalid number of rows in board data");
                }
            }
            return this;
        }

        private void processHeader(String headerLine) throws IOException {
            String[] players = headerLine.split(";");
            if (players.length != 2) {
                throw new IOException("Header must contain exactly two players");
            }
            Player[] parsedPlayers = new Player[2];
            for (int i = 0; i < 2; i++) {
                String[] playerData = players[i].split("-");
                if (playerData.length != 2) {
                    throw new IOException("Invalid player format");
                }
                try {
                    Color color = Color.valueOf(playerData[1].toUpperCase());
                    parsedPlayers[i] = new Player(playerData[0], color);
                } catch (IllegalArgumentException e) {
                    throw new IOException("Invalid color in player data", e);
                }
            }
            if (parsedPlayers[0].color() == parsedPlayers[1].color()) {
                throw new IOException("Players cannot have the same color");
            }
            setPlayerOne(parsedPlayers[0]);
            setPlayerTwo(parsedPlayers[1]);
        }

        private void processBoardLine(String line, int row) throws IOException {
            String[] pieces = line.split(";");
            if (pieces.length != getBoard().getSize()) {
                throw new IOException("Invalid number of pieces in row");
            }
            for (int col = 0; col < pieces.length; col++) {
                String pieceStr = pieces[col].trim();
                if (pieceStr.equals("_")) {
                    continue;
                }
                String[] pieceData = pieceStr.split(",");
                if (pieceData.length != 2) {
                    throw new IOException("Invalid piece format");
                }
                try {
                    PieceType type = PieceType.valueOf(pieceData[0]);
                    Color color = Color.valueOf(pieceData[1]);
                    getBoard().putPieceOnBoard(new Position(col, row), new Piece(color, type));
                } catch (IllegalArgumentException e) {
                    throw new IOException("Invalid piece type or color", e);
                }
            }
        }

        /**
         * Read Game data from input file.
         *
         * @param file input file.
         * @return the object with info from the data.
         * @throws IOException on read error.
         */
        @Override
        public Builder read(File file) throws IOException {
            read(file, false);
            return this;
        }

        /**
         * Read Game data from input file.
         *
         * @param file      input file.
         * @param hasHeader is true if the stream has header.
         * @return the object with info from the data.
         * @throws IOException on read error.
         */
        @Override
        public Builder read(File file, boolean hasHeader) throws IOException {
            try (FileInputStream fis = new FileInputStream(file)) {
                read(fis, hasHeader);
            }
            return this;
        }
    }

}
