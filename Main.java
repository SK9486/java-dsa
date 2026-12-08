import java.util.*;

class Main {
   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int n = sc.nextInt();
      int[][] matx = new int[n][n];
      for (int i = 0; i < n; i++) {
         for (int j = 0; j < n; j++) {
            matx[i][j] = sc.nextInt();
         }
      }
      boolean[][] tracer = new boolean[n][n];
      if (n == 1) {
         System.out.println("1");
         return;
      }
      bfs(matx, tracer, n, n, 1, new int[] { 0, 0 });
   }

   public static void bfs(int[][] grid, boolean[][] tracker, int r, int c, int step, int[] start) {
      LinkedList<int[]> queue = new LinkedList<>();
      queue.addLast(start);
      int size = queue.size();
      tracker[start[0]][start[1]] = true;
      while (!queue.isEmpty()) {
         for (int x = 0; x < size; x++) {
            int[] popped = queue.removeFirst();
            int i = popped[0];
            int j = popped[1];
            int poppedVal = grid[i][j];
            // System.out.println("i : " + i + " j : " + j + " popped : " + poppedVal);
            int[][] dirs = { { i + 1, j }, { i - 1, j }, { i, j - 1 }, { i, j + 1 } };
            for (int[] dir : dirs) {
               int a = dir[0];
               int b = dir[1];
               if (a >= 0 && b >= 0 && a < r && b < c && !tracker[a][b]) {

                  int val = grid[a][b];
                  if (step % 2 == 0 && val > poppedVal) {
                     queue.add(new int[] { a, b });
                     // System.out.println("added : (even step ) : " + a + " " + b + " step : " +
                     // step);
                     tracker[a][b] = true;
                     if (a == r - 1 && b == c - 1) {
                        System.out.println((step + 1));
                        // System.out.println("cell_eaten : " + (step + 1));
                        return;
                     }
                  }
                  // odd => <
                  if (step % 2 != 0 && val < poppedVal) {
                     // System.out.println("odd " + a + " " + b);
                     queue.add(new int[] { a, b });
                     // System.out.println("added : (odd step ) : " + a + " " + b + " step : " +
                     // step);
                     tracker[a][b] = true;
                     if (a == r - 1 && b == c - 1) {
                        System.out.println((step + 1));
                        // System.out.println("cell_eaten : " + (step + 1));
                        return;
                     }
                  }

               }
            }
         }
         step++;
         size = queue.size();
         // System.out.println("size : " + size + " step : " + step);
      }
      // System.out.println("No valid paths");
      System.out.println(-1);

   }

}