import java.util.*;

public class Main {
   public static void main(String[] args) {

      Scanner sc = new Scanner(System.in);
      long r = sc.nextLong();
      long c = sc.nextLong();
      int n = sc.nextInt();
      int m = sc.nextInt();
      int[] row = new int[(int) r + 1];
      int[] col = new int[(int) c + 1];

      while (n > 0) {
         int rIdx = sc.nextInt();
         int cIdx = sc.nextInt();
         row[rIdx]++;
         col[cIdx]++;
         n--;
      }
      int[] rowPrefix = prefixSum(row);
      int[] colPrefix = prefixSum(col);
      // System.out.println("row : ");
      // System.out.println(Arrays.toString(rowPrefix));
      // System.out.println("col : ");
      // System.out.println(Arrays.toString(colPrefix));

      while (m > 0) {
         int opt = sc.nextInt();
         int st = sc.nextInt();
         int ed = sc.nextInt();
         if (opt == 1) {
            System.out.println(rowPrefix[ed] - rowPrefix[st - 1]);
         } else {
            System.out.println(colPrefix[ed] - colPrefix[st - 1]);
         }
         m--;
      }
   }

   public static int[] prefixSum(int[] arr) {
      int[] prefix = new int[arr.length + 1];
      int prev = 0;
      for (int i = 1; i < arr.length; i++) {
         prev += arr[i];
         prefix[i] = prev;
      }
      return prefix;
   }
}