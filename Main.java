import java.util.*;

public class Main {
   public static void main(String[] args) {
      // inputs
      Scanner sc = new Scanner(System.in);
      HashMap<Integer, Integer> map = new HashMap<>();
      int[] counter = new int[] { 0 };
      int q = sc.nextInt();
      while (q > 0) {
         int opr = sc.nextInt();
         if (opr == 1) {
            int val = sc.nextInt();
            insert(val, map, counter);
         } else if (opr == 2) {
            int val = sc.nextInt();
            remove(val, map, counter);
         } else {
            print(counter);
         }
         q--;
      }

   }

   public static void insert(int val, HashMap<Integer, Integer> map, int[] c) {
      if (map.containsKey(val)) {
         map.put(val, map.get(val) + 1);
      } else {
         map.put(val, 1);
      }
      if (map.get(val) == 1) {
         c[0]++;
      }
      // System.out.println(val + " got inc by : " + map.get(val));
      // System.out.println("c : " + c[0]);
   }

   public static void remove(int val, HashMap<Integer, Integer> map, int[] c) {
      if (map.containsKey(val)) {
         map.put(val, map.get(val) - 1);
      }
      // System.out.println(val + " got dec by : " + map.get(val));
      // System.out.println("c : " + c[0]);
      if (map.get(val) == 0) {
         c[0]--;
      }
   }

   public static void print(int[] c) {
      System.out.println(c[0]);
   }
}