class Solution {
    public int minimumAverageDifference(int[] nums) {
        long total = 0, sum = 0;
        int n = nums.length;
        int ans = 0;
        long min = Long.MAX_VALUE;

        for (int num : nums) {
            total += num;
        }

        for (int i = 0; i < n; i++) {
            sum += nums[i];

            long leftAvg = sum / (i + 1);
            long rightAvg = (i == n - 1) ? 0 : (total - sum) / (n - i - 1);

            long diff = Math.abs(leftAvg - rightAvg);

            if (diff < min) {
                min = diff;
                ans = i;
            }
        }

        return ans;
    }
}