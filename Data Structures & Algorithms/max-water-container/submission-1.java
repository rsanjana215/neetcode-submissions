class Solution {
    public int maxArea(int[] heights) {

        int n = heights.length;
        int lp = 0, rp = n-1;
        int max = Integer.MIN_VALUE;

        while(lp < rp){
            int cur =  (rp-lp)*Math.min(heights[lp], heights[rp]);
            max = Math.max(cur, max);

            if(heights[lp] <= heights[rp]){
                lp++;
            }
            else{
                rp--;
            }
        }

        return max;
    }
}
