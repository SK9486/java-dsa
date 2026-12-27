import java.util.*;

public class Main{
    public static void main(String[] args) {

        int n = 12;
        HashMap<Integer,Integer> map = new HashMap<>();
        int ans = recursion(n, 0, 0,map);
        System.out.println("ans : "+ans);
    }
    public static int recursion(int n,int sum,int step,HashMap<Integer,Integer> map){
        if(sum == n){
            System.out.println("step : "+step);
            return step;
        }
        if(sum > n){
            System.out.println("not valid : "+step);
            return Integer.MAX_VALUE;
        }
        if(map.containsKey(sum)){
            return step + map.get(sum);
        }
        int minStep = Integer.MAX_VALUE;
        for(int i=1;i<=n;i++){
            int currSum = sum + (i*i);
            if(currSum <= n){
                    int currStep = recursion(n, currSum, step+1,map);
                    minStep = Math.min(minStep,currStep);
                }
            else{
                break;
            }
        }
        if (minStep != Integer.MAX_VALUE) {
            map.put(sum, minStep - step);
        }
        return minStep;
    }
    public static void printMap(HashMap<Integer,Integer> map){
        for(int key : map.keySet()){
            System.out.println(key+" -> "+map.get(key));
        }
    }
}