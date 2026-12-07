class Solution {
    public int minimumBuckets(String hamsters) {
        char[] arr = hamsters.toCharArray ();
        int bucket = 0, n = arr.length;

        for (int i = 0; i < n; i++) {
            if (arr[i] != 'H') continue;

            // already fed by a bucket on the left
            if (i > 0 && arr[i - 1] == 'B') continue;

            // prefer placing a bucket on the right
            if (i + 1 < n && arr[i + 1] == '.') {
                arr[i + 1] = 'B';
                bucket++;
            } else if (i > 0 && arr[i - 1] == '.') {
                // otherwise, place a bucket on the left
                arr[i - 1] = 'B';
                bucket++;
            } else {
                // no valid position to place a bucket
                return -1;
            }
        }

        return bucket;
    }
}