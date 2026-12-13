import java.util.*;

public class Main {
   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      String str1 = sc.nextLine();
      String str2 = sc.nextLine();
      String concat = sc.nextLine();
      if (str1.contains(("" + concat.charAt(0))) && str2.contains(("" + concat.charAt(1)))) {
         System.out.println("Yes");
      } else {
         System.out.println("No");
      }
   }
}