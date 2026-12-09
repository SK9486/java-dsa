import java.util.*;

class Main {
   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int n = sc.nextInt();
      int m = sc.nextInt();
      int start = 1;
      int end = n;
      int[][] grid = adjMatx(sc, n, m);
      // printMatx(grid);
      bfs(grid, n);
   }

   public static void bfs(int[][] grid, int n) {
      // System.out.println("BFS");
      boolean[][] track = new boolean[n + 1][n + 1];
      LinkedList<int[]> queue = new LinkedList<>();
      int start = 1;
      int end = n;
      int step = 1;
      int[] all_possible_routes = grid[start];
      // System.out.println(Arrays.toString(all_possible_routes));
      for (int j = 1; j < all_possible_routes.length; j++) {
         int color = all_possible_routes[j];
         if (color != -1) {
            queue.addLast(new int[] { start, j, color, step });
         }
      }
      while (!queue.isEmpty()) {
         int[] poped = queue.removeFirst();
         int prevEnd = poped[1];
         int prevColor = poped[2];
         int prevStep = poped[3];
         if (prevEnd == end) {
            System.out.println(prevStep);
            // System.out.println("founded n");
            return;
         }
         all_possible_routes = grid[prevEnd];
         for (int j = 1; j < all_possible_routes.length; j++) {
            int color = all_possible_routes[j];
            if (color != -1 && color != prevColor) {
               queue.addLast(new int[] { prevEnd, j, color, prevStep + 1 });
            }
         }
      }
      System.out.println("-1");

   }

   public static int[][] adjMatx(Scanner sc, int n, int m) {
      int[][] matx = new int[n + 1][n + 1];
      for (int i = 0; i < n + 1; i++) {
         int[] mat = new int[n + 1];
         Arrays.fill(mat, -1);
         matx[i] = mat;
      }

      for (int i = 0; i < m; i++) {
         int st = sc.nextInt();
         int ed = sc.nextInt();
         int col = sc.nextInt();
         matx[st][ed] = col;
      }
      return matx;
   }

   public static void printMatx(int[][] matx) {
      for (int[] mat : matx) {
         System.out.println(Arrays.toString(mat));
      }
   }

   public static void printQueue(LinkedList<int[]> queue) {
      System.out.println("queue : ");
      for (int[] qu : queue) {
         System.out.println(Arrays.toString(qu));
      }
   }
}