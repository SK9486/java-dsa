import java.util.*;

class Main {
   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int n = sc.nextInt();
      int k = sc.nextInt();
      sc.nextLine();
      String pattern = sc.nextLine();
      int opr = 0;
      for (int i = 0; i < pattern.length(); i++) {
         char ch = pattern.charAt(i);
         if (ch == 'o') {
            int prev = i - k;
            if (prev >= 0) {
               char prevCh = pattern.charAt(prev);
               if (prevCh != 'o') {
                  opr++;
               }
            } else {
               opr++;
            }
         }
      }
      System.out.println(opr);
   }
}