import java.util.*;

public class Main {
   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      String str = sc.nextLine();
      HashSet<Character> set = new HashSet<>();
      for (char ch : str.toCharArray()) {
         set.add(ch);
      }
      String out = "";
      for (char ch : set) {
         out += ch;
      }
      System.out.println(out);
   }
}