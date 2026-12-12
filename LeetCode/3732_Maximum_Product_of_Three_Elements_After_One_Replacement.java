class Solution {
    public long maxProduct(int[] nums) {
        long a = 0, b = 0;

        for (int num : nums) {
            long x = Math.abs((long) num);

            if (x > a) {
                b = a;
                a = x;
            } else if (x > b) {
                b = x;
            }
        }

        return a * b * 100000L;
    }
}
