class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st = new Stack<>();
        for(int i=0; i<tokens.length; i++){
            String token = tokens[i];
            if(token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/")){
                int result = evaluate(token, st.pop(), st.pop());
                st.push(result);
            }else{
                st.push(Integer.parseInt(token));
            }
        }
        return st.peek();
    }
    public int evaluate(String token, int a, int b){
        if(token.equals("+")){
            return a+b;
        }else if(token.equals("-")){
            return b-a;
        }else if(token.equals("*")){
            return a*b;
        }else{
            return b/a;
        }
    }
}
