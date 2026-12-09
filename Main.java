import java.util.*;

class Main {
   public static void main(String[] args) {
      // int[] arr = { 4, 2, 3, 3, 3, 4, 4 };
      Scanner sc = new Scanner(System.in);
      int n = sc.nextInt();
      int[] arr = new int[n];
      for (int i = 0; i < n; i++) {
         arr[i] = sc.nextInt();
      }
      int[] left = leftPropagation(arr);
      int[] right = rightPropagation(arr);
      for (int i = 0; i < arr.length; i++) {
         int leftVal = left[i];
         int rightVal = right[i];
         System.out.print(Math.min(leftVal, rightVal) + " ");
      }
   }

   public static int[] leftPropagation(int[] arr) {
      int[] left = new int[arr.length];
      int prevIdx = -1;
      int prevVal = arr[0];
      Arrays.fill(left, Integer.MAX_VALUE);
      for (int i = 1; i < arr.length; i++) {
         int currVal = arr[i];
         if (prevVal != currVal) {
            prevIdx = i - 1;
            prevVal = currVal;
         }
         if (prevIdx != -1) {
            int val = i - prevIdx;
            left[i] = val;
         }
         // System.out.println("curr : " + currVal + " prevIdex : " + prevIdx);
      }
      // System.out.println(Arrays.toString(left));
      return left;
   }

   public static int[] rightPropagation(int[] arr) {
      int[] right = new int[arr.length];
      int prevIdx = -1;
      int prevVal = arr[arr.length - 1];
      Arrays.fill(right, Integer.MAX_VALUE);
      for (int i = arr.length - 2; i >= 0; i--) {
         int currVal = arr[i];
         if (prevVal != currVal) {
            prevIdx = i + 1;
            prevVal = currVal;
         }
         if (prevIdx != -1) {
            int val = prevIdx - i;
            right[i] = val;
         }
         // System.out.println("curr : " + currVal + " prevIdex : " + prevIdx);
      }
      // System.out.println(Arrays.toString(right));
      return right;
   }
}