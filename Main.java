import java.util.*;

public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        int[] c = new int[]{Integer.MAX_VALUE};
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        // System.out.println(Arrays.toString(arr));
       jump(0, arr, n,0,c);
       System.out.println(c[0]);
    }
    public static void jump(int i,int[] arr,int n,int step,int[] c){
        if(i >= n-1){
            // System.out.println("reached : "+i);
            // System.out.println("step : "+step);
            // if(i == n-1){
            //     System.out.println("reachged the arrr end");
            // }else{
            //     System.out.println("reached the out of the bunce");
            // }
            // System.out.println("ans : "+step);
            c[0] = Math.min(c[0],step);
            return;
        }
        int curr = arr[i];
        // System.out.print(i+" -> ");
        int extend = i + curr;
        step+=1;
        if(extend >= arr.length - 1){
            // System.out.println("can able to reach the end : "+step);
             c[0] = Math.min(c[0],step);
            return;
        }else{
            int max_i = -1;
        int max_val = -1;
        for(int j=i+1;j<=extend;j++){
            if(j<arr.length){
                int nxt = arr[j];
                // System.out.println("nxt : "+nxt+" j : "+j);
                // System.out.print(j+" ");
                if(nxt >= max_val){
                    max_val = nxt;
                    max_i = j;
                }
            }
        }
        // System.out.println();
        // System.out.println("maxval : "+max_val+" maxi : "+max_i);
        if(max_i != -1){
            jump(max_i, arr, n, step,c);
        }
        }
    }
}