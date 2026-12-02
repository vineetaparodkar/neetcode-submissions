public class Solution {
    public static boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        int i=0;
        if(s.length()==1) return false;
        while(i<s.length()){
            if(s.charAt(i)=='[' || s.charAt(i)=='(' || s.charAt(i)=='{' ){
                stack.push(s.charAt(i));
            }else{
                if(!stack.empty()){
                    Character temp = stack.pop();
                    if(s.charAt(i)==']' && temp=='['){
                        i++;
                        continue;
                    }
                    else if(s.charAt(i)=='}' && temp=='{'){
                        i++;
                        continue;
                    }
                    else if(s.charAt(i)==')' && temp=='('){
                        i++;
                        continue;
                    }else{
                        stack.push(temp);
                    }
                }else{
                    return false;
                }
            }
            i++;
        }
        return stack.empty();
    }
}
