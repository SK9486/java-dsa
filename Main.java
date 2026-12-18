class FindSumPairs {

    HashMap<Integer, Integer> map1 = new HashMap<>();
    HashMap<Integer, Integer> map2 = new HashMap<>();

    int[] nums1;
    int[] nums2;

    public FindSumPairs(int[] nums1, int[] nums2) {
        this.nums1 = nums1;
        this.nums2 = nums2;

        for (int n1 : nums1) {
            if (map1.containsKey(n1)) {
                map1.put(n1, (map1.get(n1) + 1));
            } else {
                map1.put(n1, 1);
            }
        }

        for (int n2 : nums2) {
            if (map2.containsKey(n2)) {
                map2.put(n2, (map2.get(n2) + 1));
            } else {
                map2.put(n2, 1);
            }
        }
        // System.out.println();
        // for (int key1 : map1.keySet()) {
        //     System.out.println(key1 + " -> " + map1.get(key1));
        // }
        // System.out.println();
        // for (int key2 : map2.keySet()) {
        //     System.out.println(key2 + " -> " + map2.get(key2));
        // }
        // System.out.println(Arrays.toString(this.nums1));
        // System.out.println(Arrays.toString(this.nums2));
    }

    public void add(int index, int val) {
        int ele = nums2[index];
        int added = ele + val;
        nums2[index] = added; 
        if (map2.containsKey(ele)) {
            if(map2.get(ele) == 1){
                map2.remove(ele);
            } else {
            map2.put(ele, (map2.get(ele) - 1));
            }
        }
        if (map2.containsKey(added)) {
            map2.put(added, (map2.get(added) + 1));
        } else {
            map2.put(added, 1);
        }

        //  System.out.println();
        // for (int key1 : map1.keySet()) {
        //     System.out.println(key1 + " -> " + map1.get(key1));
        // }
        // System.out.println();
        // for (int key2 : map2.keySet()) {
        //     System.out.println(key2 + " -> " + map2.get(key2));
        // }
    }

    public int count(int tot) {
        int c = 0;
        for(int val : map1.keySet()){
            if(val <= tot){
                int c1 = map1.get(val);
                int rem = tot - val;
                if(map2.containsKey(rem)){
                    int c2 = map2.get(rem);
                    c+=(c1*c2);
                }

            }
            
        }
        // System.out.println("c : "+c);
        return c;
    }
}

/**
 * Your FindSumPairs object will be instantiated and called as such:
 * FindSumPairs obj = new FindSumPairs(nums1, nums2);
 * obj.add(index,val);
 * int param_2 = obj.count(tot);
 */