class Solution {
    public int majorityElement(int[] nums) {
        int ele =nums[0];
        int streak =1;
        for(int i=1; i<nums.length; i++){
            if(streak ==0){
                ele = nums[i];
                streak =1;
            }else if(ele == nums[i]){
                streak++;
            }else{
                streak--;
            }
        }
        return ele;
    }
}