public class ChessBoard {
    public ChessPiece[][] board = new ChessPiece[8][8]; // 8x8 board
    String nowPlayer; // "White" or "Black"

    public ChessBoard(String nowPlayer) {
        this.nowPlayer = nowPlayer;
    }

    public String nowPlayerColor() {
        return this.nowPlayer;
    }

    public boolean moveToPosition(int startLine, int startColumn, int endLine, int endColumn) {
        if (!checkPos(startLine) || !checkPos(startColumn) || !checkPos(endLine) || !checkPos(endColumn)) return false;
        if (board[startLine][startColumn] == null) return false;

        // can't move opponent's piece
        if (!nowPlayer.equals(board[startLine][startColumn].getColor())) return false;

        // ask piece if it can move (each piece implements its own logic)
        if (board[startLine][startColumn].canMoveToPosition(this, startLine, startColumn, endLine, endColumn)) {

            // if king or rook moved, mark that they have moved (so castling becomes impossible later)
            String sym = board[startLine][startColumn].getSymbol();
            if ("K".equals(sym) || "R".equals(sym)) {
                board[startLine][startColumn].check = false;
            }

            // move piece (capture if exists)
            board[endLine][endColumn] = board[startLine][startColumn];
            board[startLine][startColumn] = null;

            // switch player
            this.nowPlayer = this.nowPlayerColor().equals("White") ? "Black" : "White";

            return true;
        }
        return false;
    }

    public void printBoard() {  // print board in console
        System.out.println("Turn " + nowPlayer);
        System.out.println();
        System.out.println("Player 2(Black)");
        System.out.println();
        System.out.println("\t0\t1\t2\t3\t4\t5\t6\t7");
        for (int i = 7; i > -1; i--) {
            System.out.print(i + "\t");
            for (int j = 0; j < 8; j++) {
                if (board[i][j] == null) {
                    System.out.print(".." + "\t");
                } else {
                    System.out.print(board[i][j].getSymbol() + board[i][j].getColor().substring(0, 1).toLowerCase() + "\t");
                }
            }
            System.out.println();
            System.out.println();
        }
        System.out.println("Player 1(White)");
    }

    public boolean checkPos(int pos) {
        return pos >= 0 && pos <= 7;
    }

    // queen-side castling (with rook on column 0)
    public boolean castling0() {
        if (nowPlayer.equals("White")) {
            int row = 7; // white on bottom

            if (board[row][0] == null || board[row][4] == null) return false;
            if (!board[row][0].getSymbol().equals("R") || !board[row][4].getSymbol().equals("K")) return false;
            if (board[row][1] != null || board[row][2] != null || board[row][3] != null) return false;
            if (!board[row][0].getColor().equals("White") || !board[row][4].getColor().equals("White")) return false;
            if (!board[row][0].check || !board[row][4].check) return false;

            King king = (King) board[row][4];
            // start, passing and destination squares must not be under attack
            if (king.isUnderAttack(this, row, 4) || king.isUnderAttack(this, row, 3) || king.isUnderAttack(this, row, 2))
                return false;

            ChessPiece rook = board[row][0];
            // move existing pieces (preserve objects)
            board[row][2] = king;
            board[row][2].check = false;
            board[row][3] = rook;
            board[row][3].check = false;
            board[row][4] = null;
            board[row][0] = null;

            nowPlayer = "Black";
            return true;
        } else { // Black
            int row = 0;

            if (board[row][0] == null || board[row][4] == null) return false;
            if (!board[row][0].getSymbol().equals("R") || !board[row][4].getSymbol().equals("K")) return false;
            if (board[row][1] != null || board[row][2] != null || board[row][3] != null) return false;
            if (!board[row][0].getColor().equals("Black") || !board[row][4].getColor().equals("Black")) return false;
            if (!board[row][0].check || !board[row][4].check) return false;

            King king = (King) board[row][4];
            if (king.isUnderAttack(this, row, 4) || king.isUnderAttack(this, row, 3) || king.isUnderAttack(this, row, 2))
                return false;

            ChessPiece rook = board[row][0];
            board[row][2] = king;
            board[row][2].check = false;
            board[row][3] = rook;
            board[row][3].check = false;
            board[row][4] = null;
            board[row][0] = null;

            nowPlayer = "White";
            return true;
        }
    }

    // king-side castling (with rook on column 7)
    public boolean castling7() {
        if (nowPlayer.equals("White")) {
            int row = 7; // white on bottom

            if (board[row][7] == null || board[row][4] == null) return false;
            if (!board[row][7].getSymbol().equals("R") || !board[row][4].getSymbol().equals("K")) return false;
            if (board[row][5] != null || board[row][6] != null) return false;
            if (!board[row][7].getColor().equals("White") || !board[row][4].getColor().equals("White")) return false;
            if (!board[row][7].check || !board[row][4].check) return false;

            King king = (King) board[row][4];
            // start, passing and destination squares must not be under attack
            if (king.isUnderAttack(this, row, 4) || king.isUnderAttack(this, row, 5) || king.isUnderAttack(this, row, 6))
                return false;

            ChessPiece rook = board[row][7];
            board[row][6] = king;
            board[row][6].check = false;
            board[row][5] = rook;
            board[row][5].check = false;
            board[row][4] = null;
            board[row][7] = null;

            nowPlayer = "Black";
            return true;
        } else { // Black
            int row = 0;

            if (board[row][7] == null || board[row][4] == null) return false;
            if (!board[row][7].getSymbol().equals("R") || !board[row][4].getSymbol().equals("K")) return false;
            if (board[row][5] != null || board[row][6] != null) return false;
            if (!board[row][7].getColor().equals("Black") || !board[row][4].getColor().equals("Black")) return false;
            if (!board[row][7].check || !board[row][4].check) return false;

            King king = (King) board[row][4];
            if (king.isUnderAttack(this, row, 4) || king.isUnderAttack(this, row, 5) || king.isUnderAttack(this, row, 6))
                return false;

            ChessPiece rook = board[row][7];
            board[row][6] = king;
            board[row][6].check = false;
            board[row][5] = rook;
            board[row][5].check = false;
            board[row][4] = null;
            board[row][7] = null;

            nowPlayer = "White";
            return true;
        }
    }
}
