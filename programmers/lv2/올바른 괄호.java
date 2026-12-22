import java.util.*;

class Solution {
    boolean solution(String s) {
        ArrayDeque<Character> stack = new ArrayDeque<>();
        for(char c : s.toCharArray()){
            if(!stack.isEmpty() && stack.peek() == '(' && c == ')'){
                stack.pop();
                continue;
            }
            stack.push(c);
        }
        
        if(stack.isEmpty()){
            return true;
        }
        else{
            return false;
        }
    }
}