import java.util.*;

public class Main{
    public static boolean isReached = false;
    public static void main(String[] args) {
        int[] stones = {0,1,2,3,4,8,9,11};
        int[] prfx = findPrfx(stones);
        System.out.println(Arrays.toString(prfx));
        isReached = false;
        jump(0, 1, stones.length, stones, prfx);
    }
    public static void jump(int i,int step,int n,int[] arr,int[] pfx){
        if(step <= 0){
            System.out.println("step count <= 0");
            return ;
        }
        if(i == n-1){
            isReached = true;
            System.out.println("reached the end");
            return ;
        }
        if(isReached){
            return ;
        }
        if(i == 0){
            // only one way
            int prfxCurr = pfx[i];
            for(int j=i+1;j<n;j++){
                int prfxNxt = pfx[j];
                int stpsReq = prfxNxt - prfxCurr;
                if(stpsReq == step){
                    jump(j, step, n, arr, pfx);
                }else if(stpsReq > step){
                    break;
                }
            }
        }else{
            // 3 poosible ways to move
            int[] poss = {-1,0,1};
            for(int pos : poss){
                int nxtReqStep = step + pos;
                if(nxtReqStep != 0){
                    int prfxCurr = pfx[i];
                    for(int j=i+1;j<n;j++){
                        int prfxNxt = pfx[j];
                        int stpsReq = prfxNxt - prfxCurr;
                        if(stpsReq == nxtReqStep){
                            jump(j, nxtReqStep, n, arr, pfx);
                        }else if(stpsReq > step){
                            break;
                        }
                    }
                }
            }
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