import java.util.*;

class Main {
   public static void main(String[] args) {
      String pattern = ".oooo.o..o...oo.oo..o.oo.oo..o..o..o.oo.";
      int k = 5;
      int[] seq = convertToSeq(pattern);
      // System.out.println(Arrays.toString(seq));

      int opr = 0;
      for (int i = 0; i < seq.length; i++) {
         int val = seq[i];
         if (val == 0) {
            int st = i;
            System.out.println("st : " + st);
            opr++;
            while (st < seq.length) {
               int stVal = seq[st];
               if (stVal == 2) {
                  break;
               } else if (stVal == 0) {
                  seq[st] = 1;
                  st += k;
               } else {
                  st += k;
               }
            }
            // System.out.println(Arrays.toString(seq));
         }
      }
      // System.out.println(Arrays.toString(seq));
      System.out.println("opr : " + opr);

   }

   public static int[] convertToSeq(String pattern) {
      int[] seq = new int[pattern.length()];
      for (int i = 0; i < pattern.length(); i++) {
         char ch = pattern.charAt(i);
         if (ch == 'o') {
            // lighted off state
            seq[i] = 0;
         } else {
            // no light
            seq[i] = 2;
         }
      }
      return seq;
   }
}