class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        //create list<list<integer>> to store answers
        List<List<Integer>> ans = new ArrayList<>();
        int n = nums.length;

        Arrays.sort(nums);

        for(int i=0;i<n-2;i++){

            if(i>0 && nums[i] == nums[i-1]){
                continue;
            }
            int j = i+1;
            int k = n-1;

            while(j < k){
                if(nums[i] + nums[j] + nums[k] == 0){
                    List<Integer> list = new ArrayList<>(
                        Arrays.asList(nums[i],nums[j],nums[k])
                    );

                    ans.add(list);

                    //decrease k (no duplicate)
                    k--;
                    while(k>=0 && nums[k] == nums[k+1]){
                        k--;
                    }
                    //increase j (no duplicate)
                    j++;
                    while(j<n-1 && nums[j] == nums[j-1]){
                        j++;
                    }
                }

                else if(nums[i] + nums[j] + nums[k] < 0){
                    //just increase j until it's not same as prev
                    j++;
                    while(j<n-1 && nums[j] == nums[j-1]){
                        j++;
                    }
                }

                else{
                    //just decrease k until its not same as prev
                    k--;
                    while(k>0 && nums[k] == nums[k+1]){
                        k--;
                    }
                }
            }
        }

        return ans;
    }
}
