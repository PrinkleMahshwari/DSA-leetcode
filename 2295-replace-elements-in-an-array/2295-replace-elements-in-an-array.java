class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        // sotre number -> index
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) map.put (nums[i], i);

        // process all operations
        for (int[] operation : operations) {
            int oldNum = operation[0], newNum = operation[1];

            // find index of oldNum
            int oldIndex = map.get (oldNum);

            // update the array
            nums[oldIndex] = newNum;

            // update the HashMap
            map.remove (oldNum);
            map.put (newNum, oldIndex);
        }

        return nums;
    }  
}