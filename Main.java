import java.util.*;

public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] tak = new int[N];
        ArrayList<Integer> aok = new ArrayList<>();

        for(int i=0;i<N;i++){
            tak[i] = sc.nextInt();
        }
        for(int i=0;i<N;i++){
            aok.add(sc.nextInt());
        }
        // System.out.println(Arrays.toString(tak));
        // System.out.println(aok);

        int max = -1;
        for(int i=0;i<N;i++){
            aok.addFirst(aok.removeLast());
            int c = 0;
            for(int j=0;j<N;j++){
                if(aok.get(j) == tak[j]){
                    c++;
                }
            }
            max = Math.max(max,c);
        }
        System.out.println(max);
    }
}