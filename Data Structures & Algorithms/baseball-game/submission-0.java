class Solution {
    Stack<Integer> st = new Stack<>();
    public int calPoints(String[] operations) {
        for(String operation : operations){
            if(operation.equals("+") || operation.equals("D") || operation.equals("C")){
                process(operation);
            }else{
                st.push(Integer.parseInt(operation));
            }
        }
        int len = st.size();
        int ans =0;
        for(int i=0; i<len; i++){
            ans += st.pop();
        }
        return ans;
    }
    public void process(String operation){
        if(operation.equals("+")){
            int a = st.pop();
            int b = st.pop();
            int c= a+b;
            st.push(b);
            st.push(a);
            st.push(c);
        }else if(operation.equals("D")){
            st.push(st.peek() *2);
        }else if(operation.equals("C")){
            st.pop();
        }
    }
}