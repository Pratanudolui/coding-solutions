class Solution {
    private record Group(long value, int count) {}  // how many starts have this value as their max / min

    public long subArrayRanges(int[] nums) {
        long ans = 0, cur = 0;  // cur: the sum of ranges of all subarrays that end here
        Deque<Group> highs = new ArrayDeque<>(), lows = new ArrayDeque<>();
        for (long x : nums) {
            int cnt = 1;
            while (!highs.isEmpty() && highs.peek().value() <= x) {
                Group g = highs.pop();
                cur += (x - g.value()) * g.count();  // for these starts the max grows to x
                cnt += g.count();
            }
            highs.push(new Group(x, cnt));

            cnt = 1;
            while (!lows.isEmpty() && lows.peek().value() >= x) {
                Group g = lows.pop();
                cur += (g.value() - x) * g.count();  // for these starts the min drops to x
                cnt += g.count();
            }
            lows.push(new Group(x, cnt));

            ans += cur;
        }

        return ans;
    }
}
