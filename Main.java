import java.util.*;

class Main {
   public static void main(String[] args) {
      // int[] arr = { 4, 2, 3, 3, 3, 4, 4 };
      // Scanner sc = new Scanner(System.in);
      // int n = sc.nextInt();
      // int[] arrival_time = new int[n];
      // int[] depature_time = new int[n];
      // for (int i = 0; i < n; i++) {
      // arrival_time[i] = sc.nextInt();
      // }
      // for (int i = 0; i < n; i++) {
      // depature_time[i] = sc.nextInt();
      // }
      // int[] arr = new int[1441];
      // // System.out.println(Arrays.toString(arr));
      // for (int i = 0; i < n; i++) {
      // int arrival = arrival_time[i];
      // int depature = depature_time[i];
      // int arrMin = hrToMin(arrival);
      // int depMin = hrToMin(depature);
      // System.out.println(arrMin + " " + depMin);
      // arr[arrMin]++;
      // arr[depMin + 1]--;
      // }
      // int prev = 0;
      // int max_prev = Integer.MIN_VALUE;
      // for (int i = 0; i < arr.length; i++) {
      // int curr = arr[i];
      // prev += curr;
      // max_prev = Math.max(max_prev, prev);
      // }
      // System.out.println(max_prev);
      // System.out.println(Arrays.toString(arr));
      System.out.println(hrToMin(2359));
   }

   public static int hrToMin(int time) {
      String str = "" + time;
      if (str.length() > 2) {
         int min = Integer.parseInt(str.substring(str.length() - 2));
         int hr = Integer.parseInt(str.substring(0, str.length() - 2));
         return (hr * 60) + min;
      } else {
         int min = Integer.parseInt(str);
         return min;
      }

   }
}