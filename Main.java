import java.util.*;

public class Main {
   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int n = sc.nextInt();
      int k = sc.nextInt();
      ArrayList<int[]> arr = new ArrayList<>();
      while(n>0){
         int st = sc.nextInt();
         int ed = sc.nextInt();
         arr.add(new int[]{st,ed});
         // System.out.println(st+" "+ed);
         n--;
      }
       arr.sort((a,b)->Integer.compare(a[1],b[1]));
       for(int[] ar : arr){
         // System.out.println(Arrays.toString(ar));
       }
       int ans = -1;
       int st = -1;
       int ed = -1;
       int btw = Integer.MAX_VALUE;
       int c = 0;
       for(int i =0;i<arr.size();i++){
         int[] pair = arr.get(i);
         int nSt = pair[0];
         int nEd = pair[1];
         if(st == -1 && ed == -1){
            st = nSt;
            ed = nEd;
            c++;
            // System.out.println(st+" - "+ed);
         }else if(nSt > ed){
             btw = Math.min(btw,nSt-ed);
            st = nSt;
            ed = nEd;
            c++;
            // System.out.println(st+" - "+ed);
         }
       }
       if(c == k){
         ans = Math.max(btw,ans);
       }
      //  System.out.println("btw : "+btw+" c : "+c);
      //  System.out.println();
       st = -1;
       ed = -1;
       c=0;
       for(int i =1;i<arr.size();i++){
         int[] pair = arr.get(i);
         int nSt = pair[0];
         int nEd = pair[1];
         if(st == -1 && ed == -1){
            st = nSt;
            ed = nEd;
            c++;
            // System.out.println(st+" - "+ed);
         }else if(nSt > ed){
            btw = Math.min(btw,nSt-ed);
            st = nSt;
            ed = nEd;
            c++;
            // System.out.println(st+" - "+ed);
         }
       }
       if(c == k){
         ans = Math.max(btw,ans);
       }
      // System.out.println("btw : "+btw+" c : "+c);
      //  System.out.println();

       System.out.println(ans);

   }
}