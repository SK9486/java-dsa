class Solution {
    public boolean exist(char[][] board, String str) {
        boolean[][] track = new boolean[board.length][board[0].length];
        int[] strt = findChar(board, str.charAt(0));
        if (strt[0] == -1) {
            return false;
        }
        System.out.println(Arrays.toString(strt));
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                char curr = board[i][j];
                if (curr == str.charAt(0)) {
                    // return new int[] { i, j };
                    // System.out.println(i+" : "+j);
                    boolean res = dfs(board, track, i, j, 0, str);
                    // System.out.println("res : "+res);
                    if (res) {
                        return true;
                    }
                }
            }
        }
        // dfs(board, track, strt[0], strt[1], 0, str);
        return false;
    }

    public static int[] findChar(char[][] board, char ch) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                char curr = board[i][j];
                if (curr == ch) {
                    return new int[] { i, j };
                }
            }
        }
        return new int[] { -1, -1 };
    }

    public static boolean dfs(char[][] grid, boolean[][] tracker, int i, int j, int idx, String str) {
        if (i < 0 || j < 0 || i >= grid.length || j >= grid[0].length || idx >= str.length() || tracker[i][j]) {
            return false;
        }
        if (grid[i][j] != str.charAt(idx)) {
            // System.out.println("Mismatched");
            return false;
        }
        if (idx == str.length() - 1) {
            // System.out.println("Founded");
            return true;
        }

        tracker[i][j] = true;

        boolean found = dfs(grid, tracker, i - 1, j, idx + 1, str) ||
                dfs(grid, tracker, i + 1, j, idx + 1, str) ||
                dfs(grid, tracker, i, j - 1, idx + 1, str) ||
                dfs(grid, tracker, i, j + 1, idx + 1, str);

        tracker[i][j] = false;

        return found;

        // tracker[i][j] = false;

        // return (lft || rgh || top || bot);
    }
}