import java.util.*;

public class Main{
    public static boolean isReached = false;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        int[] c = new int[]{Integer.MAX_VALUE};
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        bfs(arr,n,c);
        if(c[0] == Integer.MAX_VALUE){
            System.out.println("0");
        }else{
            System.out.println(c[0]);
        }
    }
    public static void bfs(int[] arr,int n,int[] c){
        Deque<int[]> dq = new LinkedList<>();
        boolean[] track = new boolean[n];
        // idx , step
        dq.addLast(new int[]{0,0});
        track[0] = true;
        while(!dq.isEmpty()){
            int[] poped = dq.removeFirst();
            // System.out.println("poped : "+Arrays.toString(poped));
            int idx = poped[0];
            int stp = poped[1];
            int val = arr[idx];
            int maxRange = idx + val;
            // System.out.print(idx+" -> ");
            stp+=1;
            for(int i=idx+1;i<=maxRange;i++){
                if(i >= n){
                    break;
                }else if(i == n-1){
                    // System.out.println("find one : "+stp);
                    c[0] = Math.min(c[0],stp);
                    return;
                }
                // System.out.print(i+" ");
                if(!track[i]){
                        track[i] = true;
                     dq.addLast(new int[]{i,stp});
                }
            }
        }
    }
}