import java.util.*;

public class Main {
   public static void main(String[] args) {
      // Scanner sc = new Scanner(System.in);
      // int n = sc.nextInt();
      // int q = sc.nextInt();
      HashMap<Integer, TreeSet<int[]>> map = new HashMap<>();
      // for (int i = 1; i <= n; i++) {
      // TreeSet<int[]> tree = new TreeSet<>((a, b) -> Integer.compare(a[0], b[0]));
      // map.put(i, tree);
      // }
      // while (q > 0) {
      // int lft = sc.nextInt();
      // int rgh = sc.nextInt();
      // int val = sc.nextInt();
      // map.get(val).add(new int[] { lft, rgh });
      // q--;
      // }
      // mapTravesal(map);
      TreeSet<int[]> tree = new TreeSet<>((a, b) -> {
         if (a[0] != b[0]) {
            return Integer.compare(a[0], b[0]);
         }
         return Integer.compare(a[1], b[1]);
      });
      tree.add(new int[] { 1, 5 });
      tree.add(new int[] { 2, 4 });
      tree.add(new int[] { 3, 8 });
      tree.add(new int[] { 7, 12 });
      tree.add(new int[] { 15, 18 });
      tree.add(new int[] { 16, 20 });
      tree.add(new int[] { 22, 25 });
      tree.add(new int[] { 26, 30 });
      tree.add(new int[] { 35, 40 });
      tree.add(new int[] { 50, 55 });
      map.put(1, tree);
      // mapTravesal(map);
      ArrayList<int[]> updated = rangeMerger(tree);
      for (int[] upd : updated) {
         System.out.println(Arrays.toString(upd));
      }
   }

   public static void mapTravesal(HashMap<Integer, TreeSet<int[]>> map) {
      for (int key : map.keySet()) {
         System.out.println("key : " + key);
         TreeSet<int[]> value = map.get(key);
         for (int[] ar : value) {
            System.out.println(Arrays.toString(ar));
         }
         System.out.println();
      }
   }

   public static ArrayList<int[]> rangeMerger(TreeSet<int[]> value) {
      ArrayList<int[]> updated = new ArrayList<>();
      if (value.size() > 1) {
         int[] curr = value.removeFirst();
         int[] nxt = value.removeFirst();
         while (!value.isEmpty()) {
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
               // System.out.println(cx + " " + cy + " : " + nx + " " + cy);
               curr = new int[] { cx, Math.max(cy, ny) };
               nxt = value.removeFirst();
            } else {
               // no overlap
               updated.add(curr);
               curr = value.removeFirst();
               nxt = value.removeFirst();
            }
         }
      } else {
         updated = new ArrayList<>(value);
      }
      return updated;
   }
}