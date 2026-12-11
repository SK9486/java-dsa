import java.util.*;
import java.util.stream.Gatherer.Integrator;

public class Main {
   public static void main(String[] args) {
      // inputs
      Scanner sc = new Scanner(System.in);
      int n = sc.nextInt();
      int m = sc.nextInt();
      HashMap<Integer, ArrayList<int[]>> inpMap = new HashMap<>();
      // map => st -> [ed,cost]
      for (int i = 1; i <= n; i++) {
         ArrayList<int[]> arr = new ArrayList<>();
         inpMap.put(i, arr);
      }
      // input storing
      for (int i = 0; i < m; i++) {
         int st = sc.nextInt();
         int ed = sc.nextInt();
         int cst = sc.nextInt();
         // bidirectional
         inpMap.get(st).add(new int[] { ed, cst });
         inpMap.get(ed).add(new int[] { st, cst });
      }

      int[] costTable = new int[n + 1];
      // start node cost 0 and other infinite
      Arrays.fill(costTable, Integer.MAX_VALUE);
      costTable[1] = 0;
      System.out.println("costTable : ");
      System.out.println(Arrays.toString(costTable));

      mapTravesal(inpMap);

      // algo
      dijkstraAlgorithm(inpMap, costTable, 1);

      System.out.println("cost table : ");
      System.out.println(Arrays.toString(costTable));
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

   public static void dijkstraAlgorithm(HashMap<Integer, ArrayList<int[]>> map, int[] costTable, int startNode) {
      // map => st -> [ed,cost]
      PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[1], b[1]));
      ArrayList<int[]> possible_paths = map.get(startNode);
      System.out.println("possible paths : ");

      for (int[] path : possible_paths) {
         System.out.println(Arrays.toString(path));
         int currCost = path[1];
         int endNode = path[0];
         int tableCost = costTable[endNode];
         System.out.println("currCost : " + currCost + " endNode : " + endNode + " tableCost : " + tableCost);
         if (currCost < tableCost) {
            System.out.println("currCost > tableCost : ");
            // update table
            costTable[endNode] = currCost;
            // add to the pq
            pq.add(path);
         }
      }

      System.out.println("cost table : ");
      System.out.println(Arrays.toString(costTable));

      while (!pq.isEmpty()) {
         int[] poped = pq.poll();
         System.out.println("poped : ");
         System.out.println(Arrays.toString(poped));
         int prevEd = poped[0];
         int prevCost = poped[1];
         int prevTableCost = costTable[prevEd];
         possible_paths = map.get(prevEd);
         // checking if the cost matches with the cost table
         if (prevTableCost == prevCost) {
            System.out.println("accpected : ");
            for (int[] path : possible_paths) {
               int currCost = path[1] + prevCost;
               int endNode = path[0];
               int tableCost = costTable[endNode];
               System.out.println("currCost : " + currCost + " endNode : " + endNode + " tableCost : " + tableCost);
               if (currCost < tableCost) {
                  System.out.println("currCost < tableCost");
                  // update table
                  costTable[endNode] = currCost;
                  // add to the pq
                  pq.add(new int[] { endNode, currCost });
               }
            }
            System.out.println("cost table : ");
            System.out.println(Arrays.toString(costTable));
         } else {
            System.out.println("eliminated");
         }
      }

      System.out.println("pq : ");
      for (int[] arr : pq) {
         System.out.println(Arrays.toString(arr));
      }
   }
}