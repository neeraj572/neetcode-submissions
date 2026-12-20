class Solution {
    public void rotate(int[] nums, int k) {
        k = k%nums.length;
        //rotate whole
        swap(nums, 0, nums.length-1);
        //rotate first k
        swap(nums, 0, k-1);
        //rotate remaining
        swap(nums, k, nums.length-1);

    }
    public void swap(int[] arr, int start, int end){
        while(start<end){
            int temp = arr[start];
            arr[start++] = arr[end];
            arr[end--]= temp;
        }
    }
}