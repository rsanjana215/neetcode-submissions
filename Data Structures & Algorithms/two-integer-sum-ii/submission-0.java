class Solution {
    public int[] twoSum(int[] arr, int target) {
        int f = 0, l = arr.length-1;
        int[] res = new int[2];

        while(f < l){
            if(arr[f] + arr[l] < target){
                f++;
            }
            else if(arr[f] + arr[l] > target){
                l--;
            }
            else if(arr[f] + arr[l] == target){
                res[0] = f+1;
                res[1] = l+1;

                return res;
            }
        }

        return res;
    }
}
