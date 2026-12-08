import java.util.*;

class Main {
   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      // int[][] monsters = { { 1, 1000 }, { 9, 100 }, { 2, 10 }, { 1, 1 }, { 3, 10000
      // } };
      int n = sc.nextInt();
      int[][] monsters = new int[n][2];
      for (int i = 0; i < n; i++) {
         int monster_level = sc.nextInt();
         int monster_points = sc.nextInt();
         int[] monster = { monster_level, monster_points };
         monsters[i] = monster;
      }
      long[] minPoints = new long[] { Long.MAX_VALUE };
      backtracking(1, 0L, 0, monsters, minPoints);
      if (minPoints[0] == Long.MAX_VALUE) {
         // System.out.println("not possible");
         System.out.println("-1");
      } else {
         // System.out.println("possible sol : " + minPoints[0]);
         System.out.println(minPoints[0]);
      }
   }

   public static void backtracking(int max_level, long total_points, int i, int[][] monsters, long[] minStrength) {
      int monster_level = monsters[i][0];
      int points_gain = monsters[i][1];
      // System.out.println("monster level : " + monster_level);
      // System.out.println("points gain : " + points_gain);
      if (i == monsters.length - 1) {
         // System.out.println("i : " + i);
         // System.out.println("max_level : " + max_level);
         // System.out.println("total_points : " + total_points);
         int lastMonster_level = monsters[monsters.length - 1][0];
         long lastMonster_points = monsters[monsters.length - 1][1];
         if (max_level >= lastMonster_level) {
            long finalPoints = total_points + lastMonster_points;
            minStrength[0] = Math.min(finalPoints, minStrength[0]);
         }
         return;
      }
      if (monster_level <= max_level) {
         long new_total_point = total_points + points_gain;
         int new_max_level = max_level + 1;
         // defeats
         // System.out.println("defeated...");
         backtracking(new_max_level, new_total_point, i + 1, monsters, minStrength);
         backtracking(max_level, total_points, i + 1, monsters, minStrength);
      } else {
         // not defeat (skip on)
         // System.out.println("skip on...");
         backtracking(max_level, total_points, i + 1, monsters, minStrength);
      }
   }
}
