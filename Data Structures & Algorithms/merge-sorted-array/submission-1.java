class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int counter = m+n-1;
        int left= m-1;
        int right = n-1;
        while(right >=0){
            if(left >=0 && nums1[left] > nums2[right]){
                nums1[counter--] = nums1[left--];
            }else{
                nums1[counter--] = nums2[right--];
            }
        }
    }
}