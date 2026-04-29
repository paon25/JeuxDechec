public class Reine extends Piece {

    public Reine(int row, int col) {
        super(row, col);
    }

    @Override
    public boolean isValidMove(int newRow, int newCol) {

        if (this.row == newRow) {
            return true;
        }

        if (this.col == newCol) {
            return true;
        }

        if (Math.abs(this.row - newRow) == Math.abs(this.col - newCol)) {
            return true;
        }

        return false;
    }
}