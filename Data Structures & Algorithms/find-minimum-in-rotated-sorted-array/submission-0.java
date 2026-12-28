class Solution {
    public int findMin(int[] nums) {
        int min =0, max = nums.length-1;
        int ans =nums[0];
        while(min<=max){
            int mid = min + (max - min)/2;
            if(nums[mid] < nums[0]){
                ans = nums[mid];
                max = mid -1;
            }else if(nums[mid] >=nums[0]){
                min = mid+1;
            }
        }
        return ans;
    }
}
