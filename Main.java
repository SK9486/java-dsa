import java.util.*;

public class Main {
public static void main(String[] args) {
   int ans = recersion(1000000000, 1, 0);
   System.out.println("final ans : "+ans);
}
public static int recersion(int x,int tar,int step){
   if(x == tar){
      // System.out.println("ans foumded == ");
      // System.out.println("x : "+x+" tar : "+tar);
      return step;
   }
   if(x < tar){
      // System.out.println("invalid ");
      // System.out.println("ans : -1");
      return Integer.MAX_VALUE;
   }
   int dv1 = -1;
   int dv2 = -1;
   if(x % 2 !=0){
      // odd
       dv1 = x/2;
      dv1++;
       dv2 = x/2;
      //  System.out.println("odd : "+dv1+" "+dv2);
   }else{
      // even
       dv1 = x/2;
       dv2 = x/2;
      //  System.out.println("even : "+dv1+" "+dv2);
   }
   int st1 = recersion(dv1, tar, step+1);
   int st2 = recersion(dv2, tar, step+1);
   return Math.min(st1,st2);
}
}
