class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder ();

        for (String word : words) {

            // append the current word
            sb.append (word);

            // constructed string is too long
            if (sb.length () > s.length ()) return false;

            // check if the prefix matches s
            if (sb.toString ().equals (s)) return true;
        }

        // no matching prefix found
        return false;
    }
}