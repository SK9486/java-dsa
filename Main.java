import java.io.*;
import java.util.*;

public class Main {
   public static void main(String[] args) throws IOException {
      BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
      int n = Integer.parseInt(br.readLine().trim());
      int[] arr = new int[n], dep = new int[n];
      StringTokenizer st = new StringTokenizer(br.readLine());
      for (int i = 0; i < n; i++)
         arr[i] = Integer.parseInt(st.nextToken());
      st = new StringTokenizer(br.readLine());
      for (int i = 0; i < n; i++)
         dep[i] = Integer.parseInt(st.nextToken());
      Arrays.sort(arr);
      Arrays.sort(dep);
      int i = 0, j = 0, current = 0, best = 0;
      while (i < n) {
         if (arr[i] <= dep[j]) {
            current++;
            best = Math.max(best, current);
            i++;
         } else {
            current--;
            j++;
         }
      }
      System.out.println(best);
   }
}

// Time complexity: O(N log N)
// Space complexity: O(N)