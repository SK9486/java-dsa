import java.util.*;

public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int W = sc.nextInt();
        sc.nextLine();
        int[] prfix = new int[W];
        // System.out.println(Arrays.toString(prfix));
        for(int i=0;i<2;i++){
            String str = sc.nextLine();
            str.trim();
            // System.out.println(str);
            for(int j=0;j<str.length();j++){
                if(str.charAt(j) == '.'){
                    prfix[j] = prfix[j] +1;
                }else{
                    prfix[j] = prfix[j] -1;
                }
            }
        }
        // System.out.println(Arrays.toString(prfix));

        int c = 0;
        for(int i=0;i<W;i++){
            if(prfix[i] == 2 || prfix[i] == 0){
                c++;
            }
        }
        System.out.println(c);
    }
}