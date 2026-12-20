class Solution {
    public boolean validPalindrome(String s) {
        boolean used =false;
        int left=0;
        int right = s.length()-1;
        while(left<right){
            if(s.charAt(left) != s.charAt(right)){
                if(valid(s, left+1, right) || valid(s, left, right-1)){
                    return true;
                }else{
                    return false;
                }
            }
            left++;
            right--;
        }
        return true;
    }
    public boolean valid(String s, int left, int right){
        while(left<right){
            if(s.charAt(left) != s.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}