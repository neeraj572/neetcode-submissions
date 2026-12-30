class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int len = temperatures.length;
        Stack<Integer> st = new Stack<>();
        int[] result = new int[temperatures.length];
        for(int i=len-1; i>=0; i--){
            while(!st.isEmpty() && temperatures[i] >= temperatures[st.peek()]){
                st.pop();
            }
            result[i] = st.isEmpty() ? 0 : st.peek() -i;

            st.push(i);
        }
        return result;
    }
}
