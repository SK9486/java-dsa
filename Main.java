import java.util.*;

public class Main {
   public static void main(String[] args) {

      Scanner sc = new Scanner(System.in);
      long r = sc.nextLong();
      long c = sc.nextLong();
      int n = sc.nextInt();
      int m = sc.nextInt();
      int[] row = new int[n];
      int[] col = new int[n];

      for (int i = 0; i < n; i++) {
         int rIdx = sc.nextInt();
         int cIdx = sc.nextInt();
         row[i] = rIdx;
         col[i] = cIdx;
      }

        Arrays.sort(row);
      Arrays.sort(col);

      while (m > 0) {
         int opt = sc.nextInt();
         int st = sc.nextInt();
         int ed = sc.nextInt();
         if (opt == 1) {
            int stLB = lowerBS(row, st);
            int edLB = upperBS(row, ed);
            // System.out.println("row : " + stLB + " " + edLB);
            System.out.println(edLB - stLB);
         } else {
            int stLB = lowerBS(col, st);
            int edLB = upperBS(col, ed);
            // System.out.println("col : " + stLB + " " + edLB);
            System.out.println(edLB - stLB);
         }
         m--;
      }

   }

   public static int lowerBS(int[] arr, int tar) {
      int st = -1;
      int ed = arr.length;
      while (st + 1 < ed) {
         int mid = st + (ed - st) / 2;
         if (arr[mid] >= tar) {
            ed = mid;
         } else {
            st = mid;

         }
      }
      return ed;
   }

   public static int upperBS(int[] arr, int tar) {
      int st = -1;
      int ed = arr.length;
      while (st + 1 < ed) {
         int mid = st + (ed - st) / 2;
         if (arr[mid] > tar) {
            ed = mid;
         } else {
            st = mid;
         }
      }
      return ed;
   }

}