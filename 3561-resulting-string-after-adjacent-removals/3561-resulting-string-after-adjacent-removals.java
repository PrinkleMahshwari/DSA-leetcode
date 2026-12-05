class Solution {

    private boolean isConsecutive (char a, char b) {
        int diff = Math.abs (a - b);

        return diff == 1 || diff == 25;
    }

    public String resultingString(String s) {
        int n = s.length ();
        char[] stack = new char[n];
        int top = 0;

        for (int i = 0; i < n; i++) {
            char current = s.charAt (i);
            // remove adjacent consecutive pair
            if (top > 0 && isConsecutive (stack[top - 1], current)) top--;
            // keep current character
            else stack[top++] = current;
        }    

        return new String (stack, 0, top);
    }
}