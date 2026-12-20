class Solution {
    public int longestConsecutive(int[] nums) {
        int ans =0;
        Map<Integer, Boolean> map = new HashMap<>();
        for(int i=0;i<nums.length; i++){
            map.put(nums[i], Boolean.FALSE);
        }
        for(int i=0; i<nums.length; i++){
            int streak =1;
            int next = nums[i]+1;
            while(map.containsKey(next) && !map.get(next)){
                map.put(next, Boolean.TRUE);
                next++;
                streak++;
            }
            int prev = nums[i]-1;
            while(map.containsKey(prev) && !map.get(prev)){
                map.put(prev, Boolean.TRUE);
                prev--;
                streak++;
            }
            ans = Math.max(ans, streak);
        }
        return ans;
    }
}
