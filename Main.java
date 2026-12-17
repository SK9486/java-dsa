class Solution {
    public List<String> findWords(char[][] board, String[] words) {
        List<String> lst = new ArrayList<>();
        boolean[][] track = new boolean[board.length][board[0].length];
        int[] gridFreq = freqCheckGrid(board);
        for (String word : words) {
            if (wordFilter(word, gridFreq)) {
                // System.out.println(word+" : "+"yes ");
                boolean found = findWord(board, word, track);
                // System.out.println(word + " : "+found);
                if (found) {
                    lst.add(word);
                }
            }
        }
        return lst;
    }

    public static boolean findWord(char[][] board, String str, boolean[][] track) {

        // int[] strt = findChar(board, str.charAt(0));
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

    public static boolean wordFilter(String word, int[] gridFreq) {
        int[] freq = new int[27];
        for (char ch : word.toCharArray()) {
            freq[ch - 'a']++;
        }
        for (int i = 0; i < 27; i++) {
            int frq = freq[i];
            int grdFrq = gridFreq[i];
            if (frq > grdFrq) {
                return false;
            }
        }
        return true;
    }

    public static int[] freqCheckGrid(char[][] board) {
        int[] freq = new int[27];
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                freq[board[i][j] - 'a']++;
            }
        }
        System.out.println(Arrays.toString(freq));
        return freq;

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