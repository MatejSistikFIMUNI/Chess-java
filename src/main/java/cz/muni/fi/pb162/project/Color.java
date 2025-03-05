package cz.muni.fi.pb162.project;

public enum Color {
    WHITE, BLACK;
    public Color getOppositeColor() {
        return this.ordinal() == WHITE.ordinal() ? BLACK : WHITE;
    }

}
