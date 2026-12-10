import java.util.*;

class Main {
   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int n = sc.nextInt();
      int m = sc.nextInt();
      // st -> (ed,clr,step,track)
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
      mapTravesal(map);
   }

   public static void bfs(HashMap<Integer, ArrayList<int[]>> map, int n) {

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