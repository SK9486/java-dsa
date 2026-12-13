import java.util.*;

public class Main {
   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int n = sc.nextInt();
      sc.nextLine();
      String str = sc.nextLine();
      int minOprs = Integer.MAX_VALUE;
      // prefixSum(str);

      int[] prefix_sum = new int[str.length() + 1];
      // ArrayList<Integer> onesIdx = new ArrayList<>();
      int prev = 0;
      for (int i = 0; i < str.length(); i++) {
         char ch = str.charAt(i);
         if (ch == '1') {
            // onesIdx.add(i + 1);
            prev += 1;
         }
         prefix_sum[i + 1] = prev;
      }
      // System.out.println(Arrays.toString(prefix_sum));

      // System.out.println("onesIDx : ");
      // System.out.println(onesIdx);

      int totalOnes = prefix_sum[prefix_sum.length - 1];
      // System.out.println("totalOnes : " + totalOnes);

      for (int i = 0; i < n; i++) {
         int stIdx = i + 1;
         int edIdx = stIdx + totalOnes - 1;
         if (edIdx < prefix_sum.length) {
            int seqOnes = prefix_sum[edIdx] - prefix_sum[stIdx - 1];
            int remOnesReq = totalOnes - seqOnes;
            minOprs = Math.min(minOprs, remOnesReq);
            // System.out.println("seqOnes : " + seqOnes);
         }
      }
      if (minOprs == Integer.MAX_VALUE) {
         minOprs = 0;
      }
      System.out.println(minOprs);
   }

}