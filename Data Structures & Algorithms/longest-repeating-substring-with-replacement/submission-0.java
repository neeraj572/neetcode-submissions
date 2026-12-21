class Solution {
    public int characterReplacement(String s, int k) {
        int[] arr = new int[26];
        int maxFreq =0;
        int result=0;
        int left =0;
        for(int right =0; right<s.length(); right++){
            char c = s.charAt(right);
            arr[c -'A']++;
            maxFreq = Math.max(maxFreq, arr[c-'A']);
            int windowSize = right -left+1;
            if(windowSize - maxFreq > k){
                arr[s.charAt(left) -'A']--;
                left++;
            }
            windowSize = right -left +1;
            result = Math.max(result, windowSize);
        }
        return result;
    }
}
