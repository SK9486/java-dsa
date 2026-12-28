import java.util.*;

public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        while(n>0){
            System.out.println(omelette(sc));
            n--;
        }
    }

    public static int omelette(Scanner sc){
        int N = sc.nextInt();
        int D = sc.nextInt();
        int[] purchasesArr = new int[N];
        int[] usedArr = new int[N];
        for(int i=0;i<N;i++){
            purchasesArr[i] = sc.nextInt();
        }
        for(int i=0;i<N;i++){
            usedArr[i] = sc.nextInt();
        }
        Deque<Integer> dq = new ArrayDeque<>();
        for(int i=1;i<=N;i++){
            System.out.println("day "+i+" : ");
            int purch =purchasesArr[i-1];
            int used = usedArr[i-1];
            System.out.println(purch+" "+used);
            // morn
            dq.addLast(purch);
            System.out.println("morning : ");
            System.out.println(dq);
            // even
            while(used > 0){
                int poped = dq.removeFirst();
                int rem = poped - used;
                if(rem > 0){
                    dq.addFirst(rem);
                }
                used -= poped;
            }
            System.out.println("even : ");
            System.out.println(dq);
            // after
            while(dq.size() > D){
                dq.removeFirst();
            }
            System.out.println("after : ");
            System.out.println(dq);

            System.out.println();
        }
        int eggslefted = 0;
        while(!dq.isEmpty()){
            eggslefted+=dq.pop();
        }
        return eggslefted;
    }
}