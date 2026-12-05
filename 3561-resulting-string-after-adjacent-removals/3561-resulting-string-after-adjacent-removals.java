
class Solution {
    public String resultingString(String s) {
        StringBuilder stack = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char current = s.charAt(i);
            if (stack.length() > 0) {
                char top = stack.charAt(stack.length() - 1);
                int diff = Math.abs(current - top);
                if (diff == 1 || diff == 25) {
                    stack.deleteCharAt(stack.length() - 1);
                } 
                else {
                    stack.append(current);
                }
            } 
            else {
                stack.append(current);
            }
        }
        return stack.toString();
    }
}