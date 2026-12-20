class Solution {
    public int firstMissingPositive(int[] nums) {
        int len = nums.length;
        //clean array
        for(int i=0; i<nums.length; i++){
            if(nums[i] <=0 || nums[i] > len){
                nums[i] = len +1;
            }
        }

        //mark presence
        for(int i=0; i<len; i++){
            int num =Math.abs(nums[i]);
            if(num != len+1) {
                if(nums[num-1] >0){
                    nums[num-1] = -nums[num-1];
                }
            }
            
        }
        //find first positive
        for(int i=0; i<len; i++){
            if(nums[i] >0) return i+1;
        }
        return len+1;
    }
}