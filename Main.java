import java.util.*;

class Main{
    public static boolean isReached = false;
    public static void main(String[] args) {
        int[] nums = {3,2,0,1,4};
        isReachanble(nums, 0);
        if(isReached){
            System.out.println("YES");
        }else{
            System.out.println("NO");
        }
    }
    public static void isReachanble(int[] nums,int i){
        if(isReached){
            return;
        }
        if(i >= nums.length-1){
            System.out.println("i : "+i);
            System.out.println("reached");
            isReached = true;
            return;
        }
        int currPossibleSteps = nums[i];
        if(currPossibleSteps <= 0){
            System.out.println("not possible");
            return ;
        }
        int max_i = -1;
        int max_total  = -1;
        for(int j=1;j<=currPossibleSteps;j++){
            int new_i = i+j;
            if(new_i < nums.length){
                int len = (new_i - i)+1;
                int currStep = nums[new_i];
                int total = len + currStep;
                System.out.println("poosible : "+new_i+" - "+len);
                if(total > max_total){
                    max_i = new_i;
                    max_total = total;
                }
            }
        }
        if(max_i != -1){
            isReachanble(nums,max_i);
        }
    }
}