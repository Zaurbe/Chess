public class Pawn extends ChessPiece {

    public Pawn(String color) {
        super(color);
    }

    @Override
    public String getColor() {
        return color;
    }

    @Override
    public boolean canMoveToPosition(ChessBoard chessBoard, int line, int column, int toLine, int toColumn) {
        if (toLine < 0 || toLine > 7 || toColumn < 0 || toColumn > 7) {
            return false;
        }

        if (line == toLine && column == toColumn) {
            return false;
        }

        if (column != toColumn) {
            return false;
        }

        if (color.equals("White")) {
            if (line == 1) {
                return (toLine == 2 || toLine == 3) && toLine > line;
            } else {
                return toLine == line + 1;
            }
        } else if (color.equals("Black")) {
            if (line == 6) {
                return (toLine == 5 || toLine == 4) && toLine < line;
            } else {
                return toLine == line - 1;
            }
        }

        return false;
    }

    @Override
    public String getSymbol() {
        return "P";
    }
}