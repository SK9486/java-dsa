import java.util.*;

class Main {
   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int n = sc.nextInt();
      for (int i = 0; i < n; i++) {
         int m = sc.nextInt();
         if (checkPrime(m)) {
            System.out.println(findPrime(m));
         } else {
            System.out.println(-1);
         }
      }
   }

   public static String findPrime(int m) {
      TreeSet<Integer> tree = new TreeSet<>();
      String prime = "2357";
      String num = "" + m;
      for (char ch : num.toCharArray()) {
         String chs = "" + ch;
         if (prime.contains(chs)) {
            tree.add(Integer.parseInt(chs));
         }
      }
      String out = "";
      while (!tree.isEmpty()) {
         out += tree.pollFirst();
      }
      return out;
   }

   public static boolean checkPrime(int m) {
      String prime = "2357";
      String num = "" + m;
      for (char ch : num.toCharArray()) {
         String chs = "" + ch;
         if (prime.contains(chs)) {
            return true;
         }
      }
      return false;
   }
}