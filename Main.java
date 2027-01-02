import java.util.*;

public class Main{
    public static void main(String[] args) {
        int[] stones = {0,1,2,3,4,7,9,10,11};
        int n = stones.length;
        int[] prefx = findPrfx(stones);
        int[][] dp = new int[n][n];
        System.out.println(Arrays.toString(prefx));
        jump(0, 0, n, stones, prefx,dp);
        for(int[] d : dp){
            System.out.println(Arrays.toString(d));
        }
            }
    public static boolean jump(int i,int step,int n,int[] arr,int[] pfx,int[][] dp){
        if(step < 0){
            System.out.println("step count <= 0");
            return false;
        }
        if(i == n-1){
            System.out.println("reached the end");
            return true;
        }
        if(dp[i][step] == 1){
            return  true;
        }
        if(dp[i][step] == -1){
            return false;
        }
        int[] poss = {-1,0,1};
        boolean isFound = false;
        for(int pos : poss){
            int nxtReqStep = step + pos;
            if(nxtReqStep > 0){
                int prfxCurr = pfx[i];
                for(int j=i+1;j<n;j++){
                    int prfxNxt = pfx[j];
                    int stpsReq = prfxNxt - prfxCurr;
                    if(stpsReq == nxtReqStep){
                        boolean res = jump(j, nxtReqStep, n, arr, pfx,dp);
                        if(res){
                            dp[i][step] = 1;
                            return true;
                        }
                    }else if(stpsReq > nxtReqStep){
                        break;
                    }
                }
            }
        }
        if(isFound){
            dp[i][step] = 1;
            return true;
        }else{
            dp[i][step] = -1;
            return false;
        }
    }
    public static int[] findPrfx(int[] stones){
        int[] prfx = new int[stones.length];
        int sum = 0;
        for(int i=1;i<stones.length;i++){
            System.out.println(sum);
            prfx[i-1] = sum;
            sum += (stones[i]-stones[i-1]);
        }
        prfx[stones.length-1] = sum;
        return  prfx;
    }
}