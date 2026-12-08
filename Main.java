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
      bfs(matx, tracer, n, n, 1, new int[] { 0, 0 });
   }

   public static void bfs(int[][] grid, boolean[][] tracker, int r, int c, int step, int[] start) {
      LinkedList<int[]> queue = new LinkedList<>();
      queue.addLast(start);
      tracker[start[0]][start[1]] = true;
      while (!queue.isEmpty()) {
         int[] poped = queue.removeFirst();
         // System.out.println("poped : ");
         // System.out.println(Arrays.toString(poped));
         int i = poped[0];
         int j = poped[1];
         int popedVal = grid[i][j];
         // System.out.println("i : " + i + " j : " + j + " val : " + popedVal + " steps
         // : " + step);
         // System.out.println("step : " + step);
         int[][] dirs = { { i + 1, j }, { i - 1, j }, { i, j - 1 }, { i, j + 1 } };
         for (int[] dir : dirs) {
            int a = dir[0];
            int b = dir[1];

            if (a >= 0 && b >= 0 && a < r && b < c && !tracker[a][b]) {
               if (a == r - 1 && b == c - 1) {
                  System.out.println(step);
                  return;
               }
               int val = grid[a][b];
               // System.out.println("a : " + a + " b : " + b);
               // System.out.println("val : " + val);
               if (step % 2 == 0 && val > popedVal) {
                  // System.out.println("even : " + a + " " + b);
                  queue.add(new int[] { a, b });
                  tracker[a][b] = true;
               } else {
                  // odd => >
                  if (val < popedVal) {
                     // System.out.println("odd " + a + " " + b);
                     queue.add(new int[] { a, b });
                     tracker[a][b] = true;
                  }

               }
            }
         }
         step++;
      }
      // System.out.println("No valid paths");
      System.out.println(-1);
   }

}