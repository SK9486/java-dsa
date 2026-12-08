import java.util.*;

class Main {
   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int[][] monsters = { { 1, 1000 }, { 9, 100 }, { 2, 10 }, { 1, 1 }, { 3, 10000 } };
      backtracking(1, 0, 0, monsters);
   }

   public static void backtracking(int max_level, int total_points, int i, int[][] monsters) {
      int monster_level = monsters[i][0];
      int points_gain = monsters[i][1];
      System.out.println("monster level : " + monster_level);
      System.out.println("points gain : " + points_gain);
      if (i == monsters.length - 1) {
         System.out.println("i : " + i);
         System.out.println("max_level : " + max_level);
         System.out.println("total_points : " + total_points);
         return;
      }
      if (monster_level <= max_level) {
         int new_total_point = total_points + points_gain;
         int new_max_level = max_level + 1;
         // defeats
         System.out.println("defeated...");
         backtracking(new_max_level, new_total_point, i + 1, monsters);
      } else {
         // not defeat (skip on)
         System.out.println("skip on...");
         backtracking(max_level, total_points, i + 1, monsters);
      }
   }
}
