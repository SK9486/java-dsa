import java.util.*;

public class Main {
   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int n = sc.nextInt();
      int m = sc.nextInt();
      // st -> (ed 0 ,clr 1 ,step 2 ,track 3)
      HashMap<Integer, ArrayList<int[]>> map = new HashMap<>();
      for (int i = 1; i <= n; i++) {
         map.put(i, new ArrayList<>());
      }
      for (int i = 0; i < m; i++) {
         int st = sc.nextInt();
         int ed = sc.nextInt();
         int clr = sc.nextInt();
         int[] key = new int[] { ed, clr, 0, 0 };
         ArrayList<int[]> value = map.get(st);
         value.add(key);
      }
      // mapTravesal(map);
      bfs(map, n);
   }

   public static void bfs(HashMap<Integer, ArrayList<int[]>> map, int n) {
      LinkedList<int[]> queue = new LinkedList<>();
      // first ele added up
      int st = 1;
      ArrayList<int[]> possible_paths = map.get(st);
      for (int i = 0; i < possible_paths.size(); i++) {
         int[] possible_path = possible_paths.get(i);
         if (possible_path[3] == 0) {
            // step count inc
            possible_path[2] = 1;
            // visited true
            possible_path[3] = 1;
            queue.addLast(possible_path);
         }

         // System.out.println(Arrays.toString(possible_path));
      }

      while (!queue.isEmpty()) {
         int[] poped = queue.removeFirst();
         // System.out.println("poped : ");
         // System.out.println(Arrays.toString(poped));
         // (ed 0 ,clr 1 ,step 2 ,track 3)
         int prevEd = poped[0];
         int prevStep = poped[2];
         int prevColr = poped[1];
         if (prevEd == n) {
            // System.out.println("Reached end : " + prevStep);
            System.out.println(prevStep);
            return;
         }
         possible_paths = map.get(prevEd);
         for (int i = 0; i < possible_paths.size(); i++) {
            int[] possible_path = possible_paths.get(i);
            // System.out.println(Arrays.toString(possible_path));
            if (possible_path[1] != prevColr && possible_path[3] == 0) {
               // step count inc
               possible_path[2] = (prevStep + 1);
               // visited true
               possible_path[3] = 1;
               queue.addLast(possible_path);
            }
         }
         // System.out.println("not abe to reach n : -1");
      }
      System.out.println("-1");
   }

   public static void mapTravesal(HashMap<Integer, ArrayList<int[]>> map) {
      for (int key : map.keySet()) {
         System.out.println("key : " + key);
         ArrayList<int[]> value = map.get(key);
         for (int[] ar : value) {
            System.out.println(Arrays.toString(ar));
         }
         System.out.println();
      }
   }
}