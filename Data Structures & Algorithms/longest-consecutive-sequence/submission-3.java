class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();

        int n = nums.length;
        for(int i=0;i<n;i++){
            set.add(nums[i]);
        }

        int longest = 1;
        if(nums.length == 0){
            longest = 0;
        }
        for(int i=0;i<n;i++){
            if(set.contains(nums[i] - 1)){
                continue;
            }
            else{
                int x = nums[i];
                int count = 1;
                while(true){
                    if(set.contains(x + 1)){
                        count++;
                        x = x+1;
                    }
                    else{
                        break;
                    }
                }

                if(count > longest){
                    longest = count;
                }
                count = 1;
            }
        }

        return longest;
    }
}
