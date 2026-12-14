import java.util.*;

public class Main {
   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int n = sc.nextInt();
      long t = sc.nextLong();
      sc.nextLine();
      ArrayList<Long> postivesDirs = new ArrayList<>();
      ArrayList<Long> negativeDirs = new ArrayList<>();
      String dirs = sc.nextLine();
      for (int i = 0; i < n; i++) {
         long curr = sc.nextLong();

         if (dirs.charAt(i) == '1') {
            postivesDirs.add(curr);
         } else {
            negativeDirs.add(curr);
         }
      }

      Collections.sort(postivesDirs);
      Collections.sort(negativeDirs);

      // System.out.println(postivesDirs);
      // System.out.println(negativeDirs);

      long sum = 0;
      for (long curr : postivesDirs) {

         long dist = (2 * t) + curr;
         int pos = lowerBound(negativeDirs, curr);
         int neg = upperBound(negativeDirs, dist);
         sum += Math.abs(pos - neg);
      }
      System.out.println(sum);
   }

   public static int upperBound(ArrayList<Long> arr, long tar) {
      int st = -1;
      int ed = arr.size();
      while (st + 1 < ed) {
         int mid = st + (ed - st) / 2;
         if (tar >= arr.get(mid)) {
            st = mid;
         } else {
            ed = mid;
         }
      }
      return ed;
   }

   public static int lowerBound(ArrayList<Long> arr, long tar) {
      int st = -1;
      int ed = arr.size();
      while (st + 1 < ed) {
         int mid = st + (ed - st) / 2;
         if (tar > arr.get(mid)) {
            st = mid;
         } else {
            ed = mid;
         }
      }
      return ed;
   }
}