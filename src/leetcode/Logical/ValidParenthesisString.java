package leetcode.Logical;

public class ValidParenthesisString {
    public boolean checkValidString(String s) {
        int minOpen = 0;
        int maxOpen = 0;

        for (char c : s.toCharArray()) {
            if (c == '(') {
                minOpen++;
                maxOpen++;
            } else if (c == ')') {
                minOpen--;
                maxOpen--;
            } else {
                minOpen--;
                maxOpen++;
            }
            minOpen = Math.max(minOpen, 0);
            if (maxOpen < 0) {
                return false;
            }
        }
        return minOpen == 0;
    }
}
