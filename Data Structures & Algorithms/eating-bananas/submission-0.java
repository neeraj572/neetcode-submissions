class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int minSpeed =1; 
        int maxSpeed =0; 
        for(int i=0; i<piles.length; i++){
            maxSpeed = Math.max(maxSpeed, piles[i]);
        }
        int ans =minSpeed;
        while(minSpeed <=maxSpeed){
            int mid = minSpeed + (maxSpeed - minSpeed)/2;
            if(canEatInTime(piles, mid, h)){
                ans = mid;
                maxSpeed = mid - 1;
            }else{
                minSpeed = mid+1;
            }
        }
        return ans;
    }
    public boolean canEatInTime(int[] piles, int speed, int totalTime){
        long timeTaken =0;
        for(int pile : piles){
            timeTaken += (long) Math.ceil( (double)pile/speed );
        }
        return timeTaken <=totalTime;
    }
}
