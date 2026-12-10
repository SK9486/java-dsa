import java.util.*;

public class Main {
   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int n = sc.nextInt();
      long total_removedWeight = 0;
      int[] indexBox = new int[n];
      int[] weight = new int[n];
      for (int i = 0; i < n; i++) {
         indexBox[i] = sc.nextInt();
      }
      for (int i = 0; i < n; i++) {
         weight[i] = sc.nextInt();
      }
      HashMap<Integer, ArrayList<Integer>> map = new HashMap<>();
      for (int i = 1; i <= n; i++) {
         ArrayList<Integer> tree = new ArrayList<>();
         map.put(i, tree);
      }

      for (int i = 0; i < n; i++) {
         int idx = indexBox[i];
         int we = weight[i];
         map.get(idx).add(we);
      }

      for (int box : map.keySet()) {
         ArrayList<Integer> val = map.get(box);
         Collections.sort(val);
         while (val.size() > 1) {
            int removedWeight = val.removeFirst();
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