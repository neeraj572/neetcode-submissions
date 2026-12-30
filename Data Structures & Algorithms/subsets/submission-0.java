class Solution {
    List<List<Integer>> result = new ArrayList<>();
    public List<List<Integer>> subsets(int[] nums) {
        backTrack(nums, 0, new ArrayList<>());
        return result;
    }
    public void backTrack(int[] nums, int index, List<Integer> current){
        if(index == nums.length){
            result.add(new ArrayList<>(current));
            return;
        }
        //include
        current.add(nums[index]);
        backTrack(nums, index+1, current);

        //undo
        current.remove(current.size() -1);

        //exclude
        backTrack(nums, index+1, current);
    }
}
