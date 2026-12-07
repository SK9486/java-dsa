import java.util.*;

import javax.print.DocFlavor.READER;

class Main {
   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int r = sc.nextInt();
      int c = sc.nextInt();
      sc.nextLine();
      int[][] grid = inputHandler(sc, r, c);
      boolean[][] tracer = new boolean[r][c];
      int[] findR = find(grid, 2, r, c);
      int[] findC = find(grid, 3, r, c);
      if (findR[0] == -1 || findC[0] == -1) {
         System.out.println("either R or C not found");
         return;
      }

      dfs(grid, tracer, r, c, findR);
      for (int[] gr : grid) {
         System.out.println(Arrays.toString(gr));
      }
   }

   private static int[][] inputHandler(Scanner sc, int r, int c) {
      System.out.println("r : " + r + " c : " + c);
      int[][] input = new int[r][c];
      for (int i = 0; i < r; i++) {
         String line = sc.nextLine();
         String[] splt = line.split(" ");
         for (int j = 0; j < c; j++) {
            String val = splt[j];
            int intVal;
            if (val.equals("R")) {
               intVal = 2;
            } else if (val.equals("C")) {
               intVal = 3;
            } else if (val.equals("0")) {
               intVal = 0;
            } else {
               intVal = 1;
            }
            input[i][j] = intVal;
         }
      }
      return input;
   }

   private static int[] find(int[][] grid, int n, int r, int c) {
      for (int i = 0; i < r; i++) {
         for (int j = 0; j < c; j++) {
            if (grid[i][j] == n) {
               return new int[] { i, j };
            }
         }
      }
      return new int[] { -1, -1 };
   }

   private static int bfs(int[][] grid, boolean[][] track, int r, int c, int[] starter, int count) {
      LinkedList<int[]> queue = new LinkedList<>();
      queue.addLast(new int[] { starter[0], starter[1], 0 });
      track[starter[0]][starter[1]] = true;
      while (!queue.isEmpty()) {
         int[] poped = queue.removeFirst();
         int i = poped[0];
         int j = poped[1];
         int val = poped[2];
         val++;
         track[i][j] = true;
         int[][] dirs = { { i - 1, j - 1 }, { i - 1, j }, { i - 1, j + 1 }, { i, j + 1 }, { i + 1, j + 1 },
               { i + 1, j }, { i + 1, j - 1 }, { i, j - 1 } };
         for (int[] dir : dirs) {
            int a = dir[0];
            int b = dir[1];
            if (a >= 0 && b >= 0 && a < r && b < c && !track[a][b]) {
               if (grid[a][b] == 0) {
                  queue.addLast(new int[] { a, b, val });
                  System.out.println("a : " + a + " b : " + b);
               } else if (grid[a][b] == 3) {
                  System.out.println("C founded : " + val);
                  return val;
               }
            }
         }
      }
      return -1;
   }

   private static void dfs(int[][] grid, boolean[][] track, int r, int c, int[] starter) {
      Stack<int[]> st = new Stack<>();
      int minDistance = Integer.MAX_VALUE;
      st.push(new int[] { starter[0], starter[1], 0 });
      track[starter[0]][starter[1]] = true;
      while (!st.isEmpty()) {
         int[] poped = st.pop();
         int i = poped[0];
         int j = poped[1];
         int val = poped[2];
         int[][] dirs = { { i - 1, j - 1 }, { i - 1, j }, { i - 1, j + 1 }, { i, j + 1 }, { i + 1, j + 1 },
               { i + 1, j }, { i + 1, j - 1 }, { i, j - 1 } };
         for (int[] dir : dirs) {
            int a = dir[0];
            int b = dir[1];
            if (a >= 0 && b >= 0 && a < r && b < c && !track[a][b]) {
               if (grid[a][b] == 0 || grid[a][b] == 3) {
                  if (grid[a][b] == 3) {
                     System.out.println("FOUND C " + (val + 1));
                     minDistance = Math.min(minDistance, (val + 1));
                  } else {
                     track[a][b] = true;
                     st.push(new int[] { a, b, (val + 1) });
                     System.out.println("a : " + a + " b : " + b + " val : " + (val + 1));
                  }
               }
            }
         }
      }
      System.out.println("Min Distance : " + minDistance);

   }
}
