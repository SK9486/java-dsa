import java.util.*;

public class Main {
   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int n = sc.nextInt();
      long total_removedWeight = 0;
      long[] indexBox = new long[n];
      long[] weight = new long[n];
      for (int i = 0; i < n; i++) {
         indexBox[i] = sc.nextInt();
      }
      for (int i = 0; i < n; i++) {
         weight[i] = sc.nextInt();
      }
      HashMap<Long, TreeSet<Long>> map = new HashMap<>();
      for (long i = 1; i <= n; i++) {
         TreeSet<Long> tree = new TreeSet<>();
         map.put(i, tree);
      }

      for (int i = 0; i < n; i++) {
         long idx = indexBox[i];
         long we = weight[i];
         map.get(idx).add(we);
      }

      for (long box : map.keySet()) {
         TreeSet<Long> val = map.get(box);
         while (val.size() > 1) {
            long removedWeight = val.removeFirst();
            total_removedWeight += removedWeight;
            // System.out.println("removed : " + removedWeight);
         }
      }
      // System.out.println("total removedVal : " + total_removedWeight);
      System.out.println(total_removedWeight);
      // for (int box : map.keySet()) {
      // TreeSet<Integer> val = map.get(box);
      // System.out.println("key : " + box);
      // System.out.println(val);
      // System.out.println();
      // }
   }
}