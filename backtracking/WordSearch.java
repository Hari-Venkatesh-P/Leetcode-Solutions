package neetcode.backtracking;

public class WordSearch {

    public static boolean exist(char[][] board, String word) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                int k = 0;
                if (board[i][j] == word.charAt(k)) {
                    int curI = i;
                    int curJ = j;
                    k++;
                    String prev = "";
                    while (k <= word.length()) {
                        if (k == word.length()) {
                            return true;
                        }
                        if (!prev.equalsIgnoreCase("left") && curJ + 1 < board[curI].length
                                && board[curI][curJ + 1] == word.charAt(k)) {
                            // RIGHT
                            prev = "right";
                            curJ = curJ + 1;
                        } else if (!prev.equalsIgnoreCase("right") && curJ - 1 >= 0
                                && board[curI][curJ - 1] == word.charAt(k)) {
                            // LEFT
                            // System.out.println("LEFT");
                            prev = "left";
                            curJ = curJ - 1;
                        } else if (!prev.equalsIgnoreCase("top") && curI + 1 < board.length
                                && board[curI + 1][curJ] == word.charAt(k)) {
                            curI = curI + 1;
                            prev = "bottom";
                            System.out.println("BOTTOM");
                            // BOTTOM
                        } else if (!prev.equalsIgnoreCase("bottom") && curI - 1 >= 0
                                && board[curI - 1][curJ] == word.charAt(k)) {
                            System.out.println("TOP");
                            prev = "top";
                            curI = curI - 1;
                            // TOP
                        } else {
                            break;
                        }
                        k++;
                    }
                }
            }
        }
        return false;
    }

    public static void main(String[] args) {
        char[][] board = new char[][] {
                { 'C', 'A', 'A' },
                { 'A', 'A', 'A' },
                { 'B', 'C', 'D' }
        };
        System.out.println(exist(board, "AAB"));
    }
}
