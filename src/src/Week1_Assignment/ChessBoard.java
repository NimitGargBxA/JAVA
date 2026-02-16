package Week1_Assignment;

import java.util.Objects;

enum Direction {
    UP(-1, 0), DOWN(1, 0), LEFT(0, -1), RIGHT(0, 1),
    UP_LEFT(-1, -1), UP_RIGHT(-1, 1), DOWN_LEFT(1, -1), DOWN_RIGHT(1, 1);

    final int dr, dc;
    Direction(int dr, int dc){
        this.dr = dr;
        this.dc = dc;
    }
}

class Board {
    private final String[][] board;

    Board(String[][] board){
        this.board = board;
    }

    boolean isValid(int r, int c){
        return r >= 0 && r <= 7 && c >= 0 && c <= 7;
    }

    String getSquare(int r, int c){
        return board[r][c];
    }

    boolean isEmpty(int r, int c){
        return Objects.equals(board[r][c], ".");
    }
}

class AttackDetector {
    private final Board b;
    AttackDetector(Board board){
        this.b = board;
    }

    boolean isSafe(int r, int c){
        if(!b.isValid(r, c) || !b.isEmpty(r, c)) return false;

        if(adjacentKing(r, c) || pawnAttack(r, c) || knightAttack(r, c)) return false;

        return true;
//        return !slidingAttacks(r, c);
    }

    boolean adjacentKing(int r, int c){
        for(Direction d: Direction.values()){
            int nr = r + d.dr;
            int nc = c + d.dc;
            return b.isValid(nr, nc) && Objects.equals(b.getSquare(nr, nc), "K");
        }
        return false;
    }

    boolean pawnAttack(int r, int c){
        int nr = r - 1;
        if(nr < 0) return false;

        return (b.isValid(nr, c - 1) && Objects.equals(b.getSquare(nr, c - 1), "P")) ||
                (b.isValid(nr, c + 1) && Objects.equals(b.getSquare(nr, c + 1), "P"));
    }

    boolean knightAttack(int r, int c){
        int[][] moves = {{-2, -1}, {-2, 1}, {2, 1}, {2, -1},
                {1, 2}, {-1, 2}, {1, -2}, {-1, -2}};

        for(int i = 0; i < 8; i++){
            int nr = r + moves[i][0];
            int nc = c + moves[i][1];

            if(b.isValid(nr, nc) && b.getSquare(nr, nc) == "N"){
                return true;
            }
        }
        return false;
    }

//    boolean slidingAttacks(int r, int c){
//
//    }

}

public class ChessBoard {
    public static String[][] board = {
            {".", ".", ".", ".", ".", ".", ".", "."},
            {".", ".", ".", ".", "P", ".", ".", "."},
            {".", ".", ".", ".", ".", ".", ".", "."},
            {".", ".", ".", ".", ".", ".", ".", "."},
            {".", ".", ".", ".", ".", ".", ".", "."},
            {".", ".", ".", ".", ".", "N", ".", "."},
            {".", ".", ".", ".", ".", ".", ".", "."},
            {".", ".", ".", ".", ".", ".", ".", "."},
    };

    public static int placedRow = 3;
    public static int placedCol = 4;

     static void main(String[] args) {
        Board b = new Board(board);
        AttackDetector attackDetector = new AttackDetector(b);
        System.out.println(attackDetector.isSafe(placedRow, placedCol));
    }
}
