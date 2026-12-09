import java.util.*;

class Main {
   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int n = sc.nextInt();
      sc.nextLine();
      String str = sc.nextLine();
      // left
      // System.out.println(str);
      int[] leftSubIdx = findSub(str);
      int[] rghtSubIdx = findSub((new StringBuilder(str).reverse().toString()));
      rghtSubIdx = new int[] { (str.length() - 1) - rghtSubIdx[1], str.length() - 1 };
      // System.out.println(Arrays.toString(leftSubIdx));
      // System.out.println(Arrays.toString(rghtSubIdx));

      slidingWind(str, leftSubIdx[1] + 1, rghtSubIdx[0] - 1, rghtSubIdx[0]);
   }

   public static void slidingWind(String str, int stIdx, int edIdx, int rghtIdx) {
      // System.out.println("stIdx : " + stIdx + " edIdx : " + edIdx + " rghtIdx : " +
      // rghtIdx);
      int winSt = stIdx;
      int winEd = stIdx;
      int a = 0;
      int b = 0;
      int c = 0;
      long sum = 0L;
      while (winEd <= edIdx) {
         char newCh = str.charAt(winEd);
         if (newCh == 'A') {
            a++;
         } else if (newCh == 'B') {
            b++;
         } else if (newCh == 'C') {
            c++;
         }
         while (winSt <= edIdx && a >= 1 && b >= 1 && c >= 1) {
            // System.out.println("one window founded : " + winSt + " " + winEd);
            sum += (rghtIdx - winEd);
            // System.out.println(str.substring(winSt, winEd + 1));
            char oldCh = str.charAt(winSt);
            winSt++;
            if (oldCh == 'A') {
               a--;
            } else if (oldCh == 'B') {
               b--;
            } else if (oldCh == 'C') {
               c--;
            }

         }
         winEd++;
      }
      // System.out.println("sum : " + sum);
      System.out.println(sum);
   }

   public static int[] findSub(String str) {
      int a = 0;
      int b = 0;
      int c = 0;
      for (int i = 0; i < str.length(); i++) {
         char ch = str.charAt(i);
         if (ch == 'A') {
            a++;
         } else if (ch == 'B') {
            b++;
         } else if (ch == 'C') {
            c++;
         }
         if (a >= 1 && b >= 1 && c >= 1) {
            return new int[] { 0, i };
         }
      }
      return new int[] { -1, -1 };
   }
}