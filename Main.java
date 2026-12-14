import java.util.*;

public class Main {
   public static void main(String[] args) {

      Scanner sc = new Scanner(System.in);
      int nCadats = sc.nextInt();
      int nVoters = sc.nextInt();

      int[] candidates = new int[nCadats];

      HashMap<Integer, int[]> map = new HashMap<>();

      for (int i = 1; i <= nVoters; i++) {
         map.put(i, new int[] { sc.nextInt(), sc.nextInt() });
      }

      for (int cad = 1; cad <= nCadats; cad++) {
         int[] votesCount = new int[nCadats];
         Arrays.fill(votesCount, 0);
         for (int voter : map.keySet()) {
            int[] choises = map.get(voter);
            if (choises[0] == cad) {
               votesCount[choises[1] - 1]++;
            } else {
               votesCount[choises[0] - 1]++;
            }
         }
         int maxVoute = 0;
         int winner = -1;
         for (int i = votesCount.length - 1; i >= 0; i--) {
            int currCunt = votesCount[i];
            if (currCunt >= maxVoute) {
               winner = i;
               maxVoute = currCunt;
            }
         }
         System.out.println(Arrays.toString(votesCount));
         System.out.println(winner + 1);
      }
      printMap(map);
   }

   public static void printMap(HashMap<Integer, int[]> map) {
      for (int key : map.keySet()) {
         System.out.print(key + " : ");
         System.out.println(Arrays.toString(map.get(key)));
      }
   }
}