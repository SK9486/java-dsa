import java.util.*;

public class Main {
   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);

      int n = sc.nextInt();
      int m = sc.nextInt();

      HashMap<Integer, ArrayList<long[]>> inpMap = new HashMap<>();

      long[] vertexCost = new long[n + 1];

      for (int i = 1; i <= n; i++) {
         vertexCost[i] = sc.nextInt();
      }

      // System.out.println("vertexCost : ");
      // System.out.println(Arrays.toString(vertexCost));

      // map => st -> [ed, cost]
      for (int i = 1; i <= n; i++) {
         inpMap.put(i, new ArrayList<>());
      }

      // input storing
      for (int i = 0; i < m; i++) {
         int st = sc.nextInt();
         int ed = sc.nextInt();
         long cst = sc.nextLong();

         // bidirectional
         inpMap.get(st).add(new long[] { ed, cst });
         inpMap.get(ed).add(new long[] { st, cst });
      }

      long[] costTable = new long[n + 1];

      // start node cost 0 and other nodes infinity
      Arrays.fill(costTable, Long.MAX_VALUE);
      costTable[1] = 0;

      // System.out.println("costTable : ");
      // System.out.println(Arrays.toString(costTable));

      // mapTravesal(inpMap);

      // algorithm
      dijkstraAlgorithm(inpMap, costTable, 1, vertexCost);

      // System.out.println("cost table : ");
      for (int i = 2; i <= n; i++) {
         System.out.print(costTable[i] + " ");
      }
   }

   public static void mapTravesal(HashMap<Integer, ArrayList<long[]>> map) {
      for (int key : map.keySet()) {
         System.out.println("key : " + key);

         ArrayList<long[]> value = map.get(key);

         for (long[] ar : value) {
            System.out.println(Arrays.toString(ar));
         }

         System.out.println();
      }
   }

   public static void dijkstraAlgorithm(
         HashMap<Integer, ArrayList<long[]>> map,
         long[] costTable,
         int startNode, long[] vertexCost) {

      // map => st -> [ed, cost]
      PriorityQueue<long[]> pq = new PriorityQueue<>(
            (a, b) -> Long.compare(a[1], b[1]));

      ArrayList<long[]> possible_paths = map.get(startNode);

      // System.out.println("possible paths : ");

      for (long[] path : possible_paths) {
         // System.out.println(Arrays.toString(path));

         // long currCost = path[1];
         int endNode = (int) path[0];
         long tableCost = costTable[endNode];

         // cost calculation

         long srcNodeCost = vertexCost[startNode];
         long dstNodeCost = vertexCost[endNode];
         long pathCost = path[1];
         long totalCost = srcNodeCost + dstNodeCost + pathCost;

         // System.out.println(
         // "currCost : " + totalCost +
         // " endNode : " + endNode +
         // " tableCost : " + tableCost);

         if (totalCost < tableCost) {
            costTable[endNode] = totalCost;

            pq.add(new long[] { endNode, totalCost });
         }
      }

      // System.out.println("cost table : ");
      // System.out.println(Arrays.toString(costTable));

      while (!pq.isEmpty()) {
         long[] poped = pq.poll();

         // System.out.println("poped : ");
         // System.out.println(Arrays.toString(poped));

         int prevEd = (int) poped[0];
         // long prevCost = poped[1];

         // long endNodeCost = vertexCost[prevEd];
         long pathCost = poped[1];
         long totalCost = pathCost;

         long prevTableCost = costTable[prevEd];

         possible_paths = map.get(prevEd);

         // checking if the cost matches with the cost table
         if (prevTableCost == totalCost) {
            // System.out.println("accepted : ");

            for (long[] path : possible_paths) {
               int endNode = (int) path[0];
               long currCost = path[1] + totalCost + vertexCost[endNode];

               long tableCost = costTable[endNode];

               // System.out.println(
               // "currCost : " + currCost +
               // " endNode : " + endNode +
               // " tableCost : " + tableCost);

               if (currCost < tableCost) {
                  costTable[endNode] = currCost;

                  pq.add(new long[] { endNode, currCost });
               }
            }

            // System.out.println("cost table : ");
            // System.out.println(Arrays.toString(costTable));

         } else {
            // System.out.println("eliminated");
         }
      }

      // System.out.println("pq : ");
      // for (long[] arr : pq) {
      // System.out.println(Arrays.toString(arr));
      // }
   }
}