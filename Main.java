import java.util.*;

public class Main {
public static void main(String[] args) {
   Scanner sc = new Scanner(System.in);
   int n = sc.nextInt();
   int m = sc.nextInt();

   HashMap<Integer,int[]> mapX = new HashMap<>();
   HashMap<Integer,int[]> mapY = new HashMap<>();
   // printMap(mapX, mapY);
   while(m>0){
      int xVal = sc.nextInt();
      int yVal = sc.nextInt();
      int[] corr = new int[]{xVal,yVal};
      if(mapX.containsKey(xVal) && mapY.containsKey(yVal)){
         xMatches(corr, mapX, mapY);
         yMatches(corr, mapX, mapY);
      }else if(mapX.containsKey(xVal)){
         xMatches(corr, mapX, mapY);
      }else if(mapY.containsKey(yVal)){
         yMatches(corr, mapX, mapY);
      }
      mapX.put(xVal,corr);
      mapY.put(yVal,corr);
      // printMap(mapX, mapY);
      m--;
   }
   System.out.println(mapX.size());
}
public static void xMatches(int[] val,HashMap<Integer,int[]> mapX,HashMap<Integer,int[]> mapY ){
   int valX = val[0];
   int valY = val[1];
   if(mapX.containsKey(valX)){
      int[] key = mapX.get(valX);
      int keyX = key[0];
      int keyY = key[1];
      if(mapY.containsKey(keyY)){
         mapY.remove(keyY);
      }
       mapX.remove(valX);
   }
}
public static void yMatches(int[] val,HashMap<Integer,int[]> mapX,HashMap<Integer,int[]> mapY ){
   int valX = val[0];
   int valY = val[1];
   if(mapY.containsKey(valY)){
      int[] key = mapY.get(valY);
      int keyX = key[0];
      int keyY = key[1];
      if(mapX.containsKey(keyX)){
         mapX.remove(keyX);
      }
       mapY.remove(valY);
   }
}

public static void printMap(HashMap<Integer,int[]> mapX,HashMap<Integer,int[]> mapY){
   System.out.println("x : ");
   for(int x : mapX.keySet()){
      System.out.println(x+" -> "+Arrays.toString(mapX.get(x)));
   }
   System.out.println("y : ");
   for(int y : mapY.keySet()){
      System.out.println(y+" -> "+Arrays.toString(mapY.get(y)));
   }
   System.out.println();
}
}