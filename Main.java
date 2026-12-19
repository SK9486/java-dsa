import java.util.*;

public class Main {
   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int n = sc.nextInt();
      int e = sc.nextInt();
      long y = sc.nextLong();
      HashMap<Integer,ArrayList<long[]>> map = new HashMap<>();
      for(int i=1;i<=(n+1);i++){
         ArrayList<long[]> arr = new ArrayList<>();
         map.put(i,arr);
      }

      // System.out.println("cost table : ");
      long[] costTable = new long[n+2];
      Arrays.fill(costTable,Long.MAX_VALUE);
      // System.out.println(Arrays.toString(costTable));
      // System.out.println();

      while(e>0){
         long st = sc.nextLong();
         long ed = sc.nextLong();
         long cst = sc.nextLong();
         map.get((int)st).add(new long[]{ed,cst});
         map.get((int)ed).add(new long[]{st,cst});
         e--;
      }
      // Y value add
      for(int i=1;i<=n;i++){
         int cst = sc.nextInt();
         map.get(i).add(new long[]{n+1,cst+y});
         map.get(n+1).add(new long[]{i,cst});
      }
      // printMap(map);


      // dijistra algo
      PriorityQueue<long[]> pq = new PriorityQueue<>((a,b)->Long.compare(a[1],b[1]));

      costTable[1] = 0;
      pq.offer(new long[]{1,0});

      while(!pq.isEmpty()){
         long[] poped = pq.poll();
         long popedNode = poped[0];
         long popedCost = poped[1];
         long popedTableCost = costTable[(int)popedNode];
         if(popedCost == popedTableCost){
             for(long[] possible_nodes : map.get((int)popedNode)){
               long currNode = possible_nodes[0];
               long currCost = possible_nodes[1];
               long totalCost = popedCost + currCost;
               long tableCost = costTable[(int)currNode];
               if(totalCost < tableCost){
                  costTable[(int)currNode] = totalCost;
                  pq.offer(new long[]{currNode,totalCost});
               }
            }
         }
      }

      //  System.out.println("cost table : ");
      //   System.out.println(Arrays.toString(costTable));
      // System.out.println();


      for(int i=2;i<=n;i++){
         System.out.print(costTable[i]+" ");
      }


   }
   public static void printMap(HashMap<Integer,ArrayList<int[]>> map){
      for(int key : map.keySet()){
        System.out.print(key+" -  ");
        for(int[] ar : map.get(key)){
         System.out.print(Arrays.toString(ar)+" ");
        }
        System.out.println();
      }
   }
}