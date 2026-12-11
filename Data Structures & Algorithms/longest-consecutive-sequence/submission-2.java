class Solution {
    public int longestConsecutive(int[] nums) {
        Arrays.sort(nums);

        int last = 0;
        if(nums.length > 0){
        last = nums[0];
        }
        int i = 1;
        int longest = 1;
        if(nums.length == 0){
            longest = 0;
        }
        int count = 1;
        int n = nums.length;
        while(i < n){
            if(nums[i] == nums[i-1]){
                i++;
                continue;
            }
            if(nums[i] - nums[i-1] == 1){
                count++;
            }
            else{
                count = 1;
            }
            last = nums[i];
            i++;
            if(count > longest){
                longest = count;
            }

        }
        return longest;
    }
}
