import java.util.*;

class Main {
   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int n = sc.nextInt();
      int unit = n % 10;
      int[] unit2Conv = { 2, 1, 0, -1, -2, -3, -4, -5, -6, -7 };
      // System.out.println("n : " + n + " unit : " + unit);
      int ans = n + unit2Conv[unit];
      if (ans <= n) {
         ans += 10;
      }
      // System.out.println("ans : " + ans);
      System.out.println(ans);
   }
}