class Solution {
    public String removeDuplicates(String s) {
        Stack<Character> stack = new Stack<>();
        for(char cur : s.toCharArray()){
            if(!stack.isEmpty() && stack.peek() == cur){
                stack.pop();
            }
            else{
                stack.push(cur);
            }
        }
        StringBuilder res = new StringBuilder();
        for(char ch : stack){
            res.append(ch);
        }
        return res.toString();
    }
}