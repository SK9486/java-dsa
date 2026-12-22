import java.util.*;

class Main{
    public static void main(String[] args) {
        ArrayList<String> arr = new ArrayList<>();
        HashSet<String> valids = new HashSet<>();
        for(int i=1;i<=26;i++){
            valids.add(""+i);
        }
        int[] c = {0};
        backtrack(0, "11106", arr,valids,c);
        System.out.println("c : "+c[0]);

    }
    public static void backtrack(int i,String str,ArrayList<String> arr,HashSet<String> valids,int[] c){
        ArrayList<String> copy = new ArrayList<>(arr);
        if(i == str.length()){
            System.out.println(arr);
            c[0]++;
            return;
        }
        for(int j=i;j<str.length();j++){
            ArrayList<String> arr2 = new ArrayList<>(copy);
            String lft = str.substring(i,j+1).trim();
            String rgh = str.substring(j+1,str.length());
            if(!lft.isEmpty() && valids.contains(lft)){
                arr2.add(lft);
                backtrack(j+1, str, arr2,valids,c);
            }
            // System.out.println(lft+" "+rgh);
        }
    }
}