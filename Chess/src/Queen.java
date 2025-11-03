public class Queen extends ChessPiece {

    public Queen(String color) {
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

        boolean rookMove = (line == toLine && column != toColumn) || (column == toColumn && line != toLine);

        int deltaLine = Math.abs(toLine - line);
        int deltaColumn = Math.abs(toColumn - column);
        boolean bishopMove = deltaLine == deltaColumn;

        return rookMove || bishopMove;
    }

    @Override
    public String getSymbol() {
        return "Q";
    }
}