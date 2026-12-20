class Solution {
    private final Random random = new Random();
    public int[] sortArray(int[] nums) {
        quickSort(nums, 0, nums.length-1);
        return nums;
    }
    public void quickSort(int arr[], int start, int end){
        if(start<end){
            int partitionIndex = partition(arr, start, end);
            quickSort(arr, start, partitionIndex-1);
            quickSort(arr, partitionIndex+1, end);
        }
    }
    public int partition(int arr[], int start, int end){
        int pivotIndex = start + random.nextInt(end - start +1);
        int temp = arr[pivotIndex];
        arr[pivotIndex]= arr[end];
        arr[end] = temp;
        int pivot = arr[end];
        int i=start -1;
        for(int j=start; j< end; j++){
            if(arr[j] < pivot){
                i++;
                temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
            }
        }
        temp = arr[i+1];
        arr[i+1] = arr[end];
        arr[end] = temp;
        return i+1;
    }
}