import java.util.*;

public class Main {
   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int n = sc.nextInt();
      int e = sc.nextInt();
      int y = sc.nextInt();
      HashMap<Integer,ArrayList<int[]>> map = new HashMap<>();
      for(int i=1;i<=(n+1);i++){
         ArrayList<int[]> arr = new ArrayList<>();
         map.put(i,arr);
      }

      System.out.println("cost table : ");
      int[] costTable = new int[n+2];
      Arrays.fill(costTable,Integer.MAX_VALUE);
      System.out.println(Arrays.toString(costTable));
      System.out.println();

      while(e>0){
         int st = sc.nextInt();
         int ed = sc.nextInt();
         int cst = sc.nextInt();
         map.get(st).add(new int[]{ed,cst});
         map.get(ed).add(new int[]{st,cst});
         e--;
      }
      // Y value add
      for(int i=1;i<=n;i++){
         int cst = sc.nextInt();
         map.get(i).add(new int[]{n+1,cst+y});
         map.get(n+1).add(new int[]{i,cst});
      }
      printMap(map);


      // dijistra algo
      PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->Integer.compare(a[1],b[1]));

      costTable[1] = 0;
      pq.offer(new int[]{1,0});

      while(!pq.isEmpty()){
         int[] poped = pq.poll();
         int popedNode = poped[0];
         int popedCost = poped[1];
         int popedTableCost = costTable[popedNode];
         if(popedCost == popedTableCost){
             for(int[] possible_nodes : map.get(popedNode)){
               int currNode = possible_nodes[0];
               int currCost = possible_nodes[1];
               int totalCost = popedCost + currCost;
               int tableCost = costTable[currNode];
               if(totalCost < tableCost){
                  costTable[currNode] = totalCost;
                  pq.add(new int[]{currNode,totalCost});
               }
            }
         }
      }

       System.out.println("cost table : ");
        System.out.println(Arrays.toString(costTable));
      System.out.println();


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