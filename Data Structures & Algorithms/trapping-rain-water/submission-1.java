class Solution {
    public int trap(int[] height) {
        int n = height.length;
        int leftMax = 0 , rightMax = 0;
        int lp = 0, rp = n-1;

        int water = 0;
        while(lp <= rp){
            if(leftMax <= rightMax){
                if(height[lp] <= leftMax){
                    water += leftMax - height[lp];
                }
                else{
                    leftMax = height[lp];
                }
                lp++;
            }
            else{
                if(height[rp] <= rightMax){
                    water += rightMax - height[rp];
                }
                else{
                    rightMax = height[rp];
                }
                rp--;
            }
        }

        return water;
    }
}
