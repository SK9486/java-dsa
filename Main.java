import java.util.*;

public class Main{
    public static boolean isFound = false;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = "catsandog";
        ArrayList<String> wordDict = new ArrayList<>(java.util.Arrays.asList("cats", "dog", "sand", "and", "cat"));
        int stIdx = 0;
        int arrIdx = 0;
        isFound = false;
        recursion(stIdx, arrIdx, s, wordDict);
    }

    public static void recursion(int stIdx,int arrIdx,String str,ArrayList<String> arr){
        if(arrIdx == arr.size()){
            System.out.println("Founded completly");
            isFound = true;
            return;
        }

        if(isFound){
            return ;
        }

        if(stIdx >= str.length()){
            System.out.println("strx out of bounded");
            return;
        }

        char currChar = str.charAt(stIdx);
        String currArr = arr.get(arrIdx);
        if(currChar == currArr.charAt(0)){
            if((stIdx + (currArr.length() - 1)) < str.length()){
                 for(int i=0;i<currArr.length();i++){
                    int j = stIdx + i;
                    char strChar = str.charAt(j);
                    char arrCurrChar = currArr.charAt(i);

                    if(strChar != arrCurrChar){
                        recursion(stIdx+1, arrIdx, str, arr);
                    }
                }
                System.out.println("one founded : "+currArr);
                recursion((stIdx+(currArr.length() - 1)), arrIdx+1, str, arr);
            }
        }else{
            recursion(stIdx+1, arrIdx, str, arr);
        }
    }
}