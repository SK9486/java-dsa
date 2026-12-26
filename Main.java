import java.util.*;

class Main{
    public static void main(String[] args) {
        int[] arr = {2,2,3,3,3,4};
        ArrayList<Integer> set = new ArrayList<>();
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int a : arr){
            if(!set.contains(a)){
                set.add(a);
            }
            map.put(a,map.getOrDefault(a,0)+1);
        }
        print(set, map);
         int maxPoints = -1;
        for(int i=0;i<set.size();i++){
            int currPoints = backtrack(new ArrayList<>(set), new HashMap<>(map), 0, i);
             maxPoints = Math.max(maxPoints,currPoints);
        }
        System.out.println(maxPoints);
    }
    public static int  backtrack(ArrayList<Integer> set ,HashMap<Integer,Integer> map,int pts,int i){
        if(set.isEmpty()){
            System.out.println("emptyed");
            System.out.println("pts : "+pts);
            return pts;
        }
        if(set.size() == 1){
            int val = set.removeFirst();
            pts += (val * (map.get(val)));
            System.out.println("size 1");
            System.out.println("pts : "+pts);
            return pts;
        }

        int curr = set.get(i);
        pts += curr;

        int nxt = curr+1;
        if(map.containsKey(nxt)){
            map.remove(nxt);
            set.remove(set.indexOf(nxt));
        }

        int prv = curr-1;
        if(map.containsKey(prv)){
            map.remove(prv);
            set.remove(set.indexOf(prv));
        }

        map.put(curr,map.get(curr)-1);

        if(map.get(curr) <= 0){
            map.remove(curr);
            set.remove(set.indexOf(curr));
        }

        int maxPoints = -1;
        for(int j=0;j<set.size();j++){
            int currPoints = backtrack(new ArrayList<>(set), new HashMap<>(map), pts, j);
            maxPoints = Math.max(maxPoints,currPoints);

        }
        return  maxPoints;

    }

    public static void print(ArrayList<Integer> set ,HashMap<Integer,Integer> map){
        System.out.println(set);
        for(int key : map.keySet()){
            System.out.println(key +" -> "+map.get(key));
        }
    }
}