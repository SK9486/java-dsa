import java.util.*;

public class Main {
   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int N = sc.nextInt();
      long k = sc.nextLong();
      long T = sc.nextLong();
      ArrayList<Long> arr = new ArrayList<>();
      arr.add(0L);
      for (int i = 1; i <= N; i++) {
         long curr = sc.nextLong();
         if (curr > T) {
            break;
         }
         arr.add(curr);
      }
      arr.add(T);
      // System.out.println(arr);

      Collections.sort(arr);
      long prev = arr.get(0);
      int sumPress = 0;
      for (int i = 1; i < arr.size(); i++) {
         long next = arr.get(i);
         long rem = next - prev;
         long press = (rem + k - 1) / k;
         if (i != 1) {
            press--;
         }
         sumPress += press;
         // System.out.println(prev + " - " + next + " = " + rem);
         // System.out.println("press : " + press);
         prev = next;
      }
      System.out.println(sumPress);
   }
}