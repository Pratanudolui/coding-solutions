class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> mp = new HashMap<>();

        for (int i = operations.length - 1; i >= 0; i--) {
            int x = operations[i][0];
            int y = operations[i][1];

            mp.put(x, mp.getOrDefault(y, y));
        }

        for (int i = 0; i < nums.length; i++) {
            nums[i] = mp.getOrDefault(nums[i], nums[i]);
        }

        return nums;
    }
}
