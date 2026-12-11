import java.util.*;

public class Main {
   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int N = sc.nextInt();
      long maxA = sc.nextLong();
      long maxB = sc.nextLong();
      ArrayList<Integer> arrA = new ArrayList<>();
      ArrayList<Integer> arrB = new ArrayList<>();
      for (int i = 0; i < N; i++) {
         arrA.add(sc.nextInt());
      }
      for (int i = 0; i < N; i++) {
         arrB.add(sc.nextInt());
      }

      ArrayList<Integer> sortA = decSort(arrA);
      // System.out.println(sortA);
      int minA = findMinDish(sortA, maxA);
      // System.out.println("minA ; " + minA);

      ArrayList<Integer> sortB = decSort(arrB);
      // System.out.println(sortB);
      int minB = findMinDish(sortA, maxB);
      // System.out.println("minB ; " + minB);

      System.out.println(Math.min(minA, minB));
   }

   public static ArrayList<Integer> decSort(ArrayList<Integer> arrL) {
      Collections.sort(arrL);
      Collections.reverse(arrL);
      return arrL;
   }

   public static int findMinDish(ArrayList<Integer> arr, long max) {
      long sum = 0;
      for (int i = 0; i < arr.size(); i++) {
         int curr = arr.get(i);
         sum += curr;
         if (sum > max) {
            return (i + 1);
         }

      }
      return arr.size();
   }
}