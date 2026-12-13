class Solution {
    public String replaceDigits(String s) {
        char[] arr = s.toCharArray ();

        // process only indices
        for (int i = 1; i < arr.length; i += 2) {
            // covert digit character into integer
            int shift = arr[i] - '0';

            // shift the previous character
            arr[i] = (char)(arr[i - 1] + shift);
        }

        return new String (arr);
    }
}