import java.util.*;

public class Main{
    public static void main(String[] args) {
        String s = "catsandog";
        // List<String> wordDict = new ArrayList<>(Arrays.asList("apple", "pen"));
List<String> wordDict = new ArrayList<>(Arrays.asList("cats", "dog", "sand", "and", "cat"));

        HashMap<Character,ArrayList<String>> map = new HashMap<>();
        for(String st : wordDict){
            char ch = st.charAt(0);
            if(map.containsKey(ch)){
                map.get(ch).add(st);
            }else{
                map.put(ch,new ArrayList<>(Arrays.asList(st)));
            }
        }
        printMap(map);
        recursion(s, map, 0);
    }

    public static boolean recursion(String str,HashMap<Character,ArrayList<String>> map,int i){
        if(i >= str.length()){
            return true;
        }
        char ch = str.charAt(i);
        System.out.println("ch : "+ch);
        if(map.containsKey(ch)){
            ArrayList<String> vals = map.get(ch);
            for(String stKey : vals){
                int p1 = i;
                int p2 = 0;
                while(p1 < str.length() && p2 < stKey.length()){
                    if(str.charAt(p1) == stKey.charAt(p2)){
                        p1++;
                        p2++;
                    }else{
                        return false;
                    }
                }
                if(p2 == stKey.length()){
                    // recursion call
                    System.out.println(stKey+" matched");
                    int newIdx = i+ p2;
                     System.out.println("new idx : "+newIdx);
                    if(recursion(str, map, i+p2)){
                        return true;
                    }
                }
            }
            return false;
        }
        return false;
    }
    public static void printMap(HashMap<Character,ArrayList<String>> map){
        for(Character ch : map.keySet()){
            System.out.print(ch+" -> ");
            System.out.println(map.get(ch));
        }
    }
}