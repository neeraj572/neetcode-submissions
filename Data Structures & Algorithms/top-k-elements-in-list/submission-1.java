class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0; i< nums.length; i++){
            map.put(nums[i], map.getOrDefault(nums[i],0)+1 );
        }
        Queue<Map.Entry<Integer,Integer>> minHeap = new PriorityQueue<>((a,b) -> a.getValue().compareTo(b.getValue()));

        for(Map.Entry<Integer,Integer> entry : map.entrySet()){
            minHeap.offer(entry);
            if(minHeap.size() > k){
                minHeap.poll();
            }
        }
        int[] result = new int[k];
        int counter =0;
        for(Map.Entry<Integer,Integer> e : minHeap){
            result[counter++] = e.getKey();
        }
        return result;
    }
}
