class Solution {
    public int numDecodings(String s) {
        // s = "11106";
        // System.out.println(s);
        int[] dp = new int[s.length()+1];
        dp[0] = 1;
        dp[1] = (s.charAt(0) >= '1' && s.charAt(0) <= '9') ? 1 : 0;
        // System.out.println(Arrays.toString(dp));
        for(int i=2;i<dp.length;i++){
            int j = i-1;
            int ans = 0;
            int ones = Integer.parseInt(""+s.charAt(j));
            int twos =Integer.parseInt(s.substring(j-1,j+1));
            // System.out.println(ones+" "+twos);
            if(ones >= 1 && ones <= 9){
                ans += dp[i-1];
            }
            if(
               twos>=10 && twos <= 26
            ){
                ans += dp[i-2];
            }
            dp[i] = ans;
            // System.out.println("i ans : "+i+" "+ans);
        }
        // System.out.println(Arrays.toString(dp));
        return dp[dp.length - 1];
    }
}