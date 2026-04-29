public abstract class Piece {
    protected int row;
    protected int col;

    public Piece(int row, int col) {
        this.row = row;
        this.col = col;
    }

    public abstract boolean isValidMove(int newRow, int newCol);

    public void move(int newRow, int newCol) {
        if (isValidMove(newRow, newCol)) {
            this.row = newRow;
            this.col = newCol;
            System.out.println("Déplacement effectué !");
        } else {
            System.out.println("Mouvement invalide !");
        }
    }
}