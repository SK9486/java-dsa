import java.io.*;
import java.util.*;

class Main {
   public static void main(String[] args) {
      String str = "A1b1C1";
      int i = 0;
      String out = "";
      while (i < str.length()) {
         char ch = str.charAt(i);
         if (Character.isAlphabetic(ch)) {
            System.out.println("ch : " + ch);
            int j = i + 1;
            String num = "";
            while (j < str.length() && Character.isDigit(str.charAt(j))) {
               num += str.charAt(j);
               j++;
            }
            for (int k = 0; k < Integer.parseInt(num); k++) {
               out += ch;
            }
            System.out.println("num : " + num);
         }
         i++;
      }
      System.out.println(out);
   }
}