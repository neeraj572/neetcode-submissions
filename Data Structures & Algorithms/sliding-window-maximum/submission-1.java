class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int result[] = new int[nums.length - k+1];
        Deque<Integer> deque = new ArrayDeque<>();
        //process first k
        for(int i=0; i<k; i++){
            while(!deque.isEmpty() && nums[deque.peekLast()] <= nums[i] ){
                deque.pollLast();
            }
            deque.offerLast(i);
        }
        int index =0;
        result[index++] = nums[deque.peekFirst()];

        //process remaining
        for(int i=k ;i<nums.length;i++){
            //remove the elements slid out of window
            if(!deque.isEmpty() && deque.peekFirst() ==i-k){
                deque.pollFirst();
            }
            while(!deque.isEmpty() && nums[deque.peekLast()] <= nums[i]){
                deque.pollLast();
            }
            deque.offerLast(i);
            result[index++] = nums[deque.peekFirst()];
        }
        return result;

    }
}
