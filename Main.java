import java.util.*;

public class Main {
   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int n = sc.nextInt();
      int q = sc.nextInt();
      // int ed = -1;
      HashMap<Integer, TreeSet<int[]>> map = new HashMap<>();
      // for (int i = 1; i <= n; i++) {

      // }
      while (q > 0) {
         int lft = sc.nextInt();
         int rgh = sc.nextInt();
         int val = sc.nextInt();
         // ed = Math.max(rgh, ed);
         if (!map.containsKey(val)) {
            TreeSet<int[]> tree = new TreeSet<>((a, b) -> {
               if (a[0] != b[0]) {
                  return Integer.compare(a[0], b[0]);
               } else {
                  return Integer.compare(a[1], b[1]);
               }
            });
            map.put(val, tree);
         }
         map.get(val).add(new int[] { lft, rgh });
         q--;
      }
      int[] prefixSum = new int[n + 2];
      for (int keys : map.keySet()) {
         TreeSet<int[]> possible_intervals = map.get(keys);
         // filterning the intervls
         ArrayList<int[]> mergedIntervals;
         if (possible_intervals.size() > 1) {
            mergedIntervals = rangeMerger(possible_intervals);
         } else {
            mergedIntervals = new ArrayList<>(possible_intervals);
         }
         for (int[] interval : mergedIntervals) {
            // adding the valid intervals to the prefix sum
            int stInt = interval[0];
            int edInt = interval[1];
            prefixSum[stInt]++;
            prefixSum[edInt + 1]--;
         }
      }
      // calcultaiong the prefix sum
      int prev = 0;
      for (int i = 0; i < prefixSum.length; i++) {
         int curr = prefixSum[i];
         prev += curr;
         if (i > 0 && i < prefixSum.length - 1) {
            System.out.print(prev + " ");
         }

      }
   }

   public static void mapTravesal(HashMap<Integer, TreeSet<int[]>> map) {
      for (int key : map.keySet()) {
         // System.out.println("key : " + key);
         TreeSet<int[]> value = map.get(key);
         for (int[] ar : value) {
            // System.out.println(Arrays.toString(ar));
         }
         // System.out.println();
      }
   }

   public static ArrayList<int[]> rangeMerger(TreeSet<int[]> value) {
      ArrayList<int[]> updated = new ArrayList<>();
      int[] curr = value.removeFirst();
      while (!value.isEmpty()) {
         int[] nxt = value.removeFirst();
         int cx = curr[0];
         int cy = curr[1];
         int nx = nxt[0];
         int ny = nxt[1];
         // System.out.println("curr : ");
         // System.out.println(Arrays.toString(curr));
         // System.out.println("next : ");
         // System.out.println(Arrays.toString(nxt));
         if (nx <= cy) {
            // overlap founded
            // System.out.println("overlaped");
            // System.out.println(cx + " " + cy + " : " + nx + " " + cy);
            curr = new int[] { cx, Math.max(cy, ny) };
         } else {
            // System.out.println("no ovelap");
            // no overlap
            updated.add(curr);
            curr = nxt;
         }
      }
      updated.add(curr);
      return updated;
   }
}