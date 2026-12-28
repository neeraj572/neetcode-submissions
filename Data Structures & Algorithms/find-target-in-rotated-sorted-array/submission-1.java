class Solution {
    public int search(int[] nums, int target) {
        //find the minimum element
        int low = 0, high = nums.length-1;
        int ans = 0;
        while(low<=high){
            int mid = low + (high-low)/2;
            if(nums[mid] >= nums[0]){
                low = mid+1;
            }else{
                ans = mid;
                high = mid -1;
            }
        }
        int index =0;
        if(target >=nums[0] && ans !=0){
            index = binarySearch(nums, 0, ans, target);
        }else{
            index = binarySearch(nums, ans, nums.length-1, target);
        }
        return index;
    }
    public int binarySearch(int[] nums, int start, int end, int target){
        while(start<=end){
            int mid = start + (end-start)/2;
            if(nums[mid] == target){
                return mid;
            }else if(nums[mid] < target){
                start = mid+1;
            }else{
                end = mid-1;
            }
        }
        return -1;
    }
}
