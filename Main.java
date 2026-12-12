import java.util.*;

public class Main {
   public static void main(String[] args) {
      // inputs
      Scanner sc = new Scanner(System.in);
      int n = sc.nextInt();
      // intilising arrs ds

      int[] loc = new int[n + 1];
      int[] count = new int[n + 1];
      int[] c = new int[] { 1 };
      // filling the rep values
      Arrays.fill(count, 1);
      for (int i = 1; i < loc.length; i++) {
         loc[i] = i;
      }
      System.out.println("count : ");
      System.out.println(Arrays.toString(count));

      System.out.println("loc : ");
      System.out.println(Arrays.toString(loc));
      int q = sc.nextInt();
      while (q > 0) {
         int m = sc.nextInt();
         if (m == 1) {
            int peg = sc.nextInt();
            int nxt = sc.nextInt();
            System.out.println(" 1 : ");
            System.out.print("peg : " + peg + " ");
            System.out.print("nxt : " + nxt + " ");
            System.out.println();
            // insert(loc, count, c, peg, nxt);
         } else {
            // print
            System.out.println("2 ");
            System.out.println(c[0]);
         }
         q--;
      }
   }

   public static void insert(int[] loc, int[] count, int[] c, int p, int n) {
      loc[p] = n;
      count[p]--;
      count[n]++;
      if (count[p] == 1) {
         c[0]--;
      }
      if (count[n] == 2) {
         c[0]++;
      }
      // System.out.println("count : ");
      // System.out.println(Arrays.toString(count));

      // System.out.println("loc : ");
      // System.out.println(Arrays.toString(loc));
      // System.out.println("c : " + c[0]);
   }
}