import java.util.*;

public class Main {
public static void main(String[] args) {
   int[][] grid = {
      {1,0,0,0},
      {0,0,0,0},
      {0,0,0,2}
   };
   boolean[][] track = new boolean[grid.length][grid[0].length];
   int[] start = find(grid,1);
   int[] c = new int[] {0};
   int pathLen = CountZeros(grid);
   System.out.println("pathLen : "+pathLen);
   dfs(grid,track,start[0],start[1],0,c,pathLen);
   System.out.println("c : "+c[0]);
}
public static int[] find(int[][] grid,int tar){
   for(int i=0;i<grid.length;i++){
      for(int j=0;j<grid[i].length;j++){
         if(grid[i][j] == tar){
            return new int[]{i,j};
         }
      }
   }
    return new int[]{-1,-1};
}

public static int CountZeros(int[][] grid){
   int c =0;
   for(int i=0;i<grid.length;i++){
      for(int j=0;j<grid[i].length;j++){
         if(grid[i][j] == 0 || grid[i][j] == 2){
            c++;
         }
      }
   }
   return c;
}
public static void dfs(int[][] grid,boolean[][] track,int i,int j,int step,int[] c,int maxLen){
   if(i<0 || j<0 || i>=grid.length || j>=grid[i].length || grid[i][j] == -1 || track[i][j]){
      return;
   }
   if(grid[i][j] == 2){
      if(step == maxLen){
         c[0]++;
      }
      System.out.println("FOUNDED : "+step);
      return;
   }
   track[i][j] = true;
   dfs(grid,track,i+1,j,step+1,c,maxLen);
   dfs(grid,track,i,j+1,step+1,c,maxLen);
   dfs(grid,track,i-1,j,step+1,c,maxLen);
   dfs(grid,track,i,j-1,step+1,c,maxLen);
   track[i][j] = false;

}
}