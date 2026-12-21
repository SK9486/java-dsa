class Solution {
    public int largestRectangleArea(int[] heights) {
        int[] lft = leftMost(heights);
        int[] rght = rightMost(heights);
        int ans = Integer.MIN_VALUE;
        for(int i=0;i<heights.length;i++){
            int lf = lft[i] + 1;
            int rg = rght[i] - 1;
            int hg = heights[i];
            int brth = (rg - lf) +1;
            int ar = hg*brth;
            ans = Math.max(ans,ar);
            //  System.out.println(lf+" "+rg+" "+hg+" "+brth+" "+ar);
            // System.out.println("ar : "+ar);
        }
        return ans;
    }

    public int[] leftMost(int[] arr) {
        // System.out.println("lrft  : ");
        int[] res = new int[arr.length];
        Stack<int[]> st = new Stack();
        for (int i = 0; i < arr.length; i++) {
            int curr = arr[i];
            // System.out.println("curr : " + curr);
            if (!st.isEmpty()) {
                int[] top = st.peek();
                // System.out.println("top : " + Arrays.toString(top));
                if (top[0] < curr) {
                    // System.out.println("top < curr : " + top[0] + " < " + curr);
                    res[i] = top[1];
                    // System.out.println("ans : " + res[i]);
                } else {
                    while (!st.isEmpty() && st.peek()[0] >= curr) {
                        // System.out.println("pop : " + Arrays.toString(st.peek()));
                        top = st.pop();
                    }
                    if (st.isEmpty()) {
                        res[i] = -1;
                        // System.out.println("ans : " + res[i]);
                    } else {
                        res[i] = st.peek()[1];
                        // System.out.println("ans : " + res[i]);
                    }
                }
            } else {
                // System.out.println("st is empty: ");
                res[i] = -1;
                // System.out.println("ans : " + res[i]);
            }
            st.push(new int[] { curr, i });
        }
        // System.out.println(Arrays.toString(res));
        return res;
    }

    public int[] rightMost(int[] arr) {
        // System.out.println("right : ");
        int[] res = new int[arr.length];
        Stack<int[]> st = new Stack();
        for (int i = arr.length - 1; i >=0 ; i--) {
            int curr = arr[i];
            // System.out.println("curr : " + curr);
            if (!st.isEmpty()) {
                int[] top = st.peek();
                // System.out.println("top : " + Arrays.toString(top));
                if (top[0] < curr) {
                    // System.out.println("top < curr : " + top[0] + " < " + curr);
                    res[i] = top[1];
                    // System.out.println("ans : " + res[i]);
                } else {
                    while (!st.isEmpty() && st.peek()[0] >= curr) {
                        // System.out.println("pop : " + Arrays.toString(st.peek()));
                        st.pop();
                    }
                    if (st.isEmpty()) {
                        res[i] = arr.length;
                        // System.out.println("ans : " + res[i]);
                    } else {
                        res[i] = st.peek()[1];
                        // System.out.println("ans : " + res[i]);
                    }
                }
            } else {
                // System.out.println("st is empty: ");
                res[i] = arr.length;
                // System.out.println("ans : " + res[i]);
            }
            st.push(new int[] { curr, i });
        }
        // System.out.println(Arrays.toString(res));
        return res;
    }
}