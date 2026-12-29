import java.util.ArrayDeque;
import java.util.Deque;
class Solution {
    public boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        stack.push(s.charAt(0));
        for(int i = 1; i < s.length(); i++) {
            char c = s.charAt(i);
            if(!stack.isEmpty() && stack.peek() == '(' && c == ')') {
                stack.pop();
            } else if(!stack.isEmpty() && stack.peek() == '[' && c == ']') {
                stack.pop();
            } else if(!stack.isEmpty() && stack.peek() == '{' && c == '}') {
                stack.pop();
            }
            else {
                stack.push(c);
            }
        }
        return stack.isEmpty();
    }
}