
class Solution {
    public int minimumAverageDifference(int[] nums) {

        long totalSum = 0;

        // Step 1: Calculate total sum
        for (int num : nums) {
            totalSum += num;
        }

        long leftSum = 0;
        long minDiff = Long.MAX_VALUE;
        int ans = 0;

        // Step 2: Check every index
        for (int i = 0; i < nums.length; i++) {

            leftSum += nums[i];

            // Left average
            long leftAvg = leftSum / (i + 1);

            // Right average
            long rightSum = totalSum - leftSum;

            long rightAvg = 0;

            if (i != nums.length - 1) {
                rightAvg = rightSum / (nums.length - i - 1);
            }

            // Calculate absolute difference
            long diff = Math.abs(leftAvg - rightAvg);

            // Update minimum difference
            if (diff < minDiff) {
                minDiff = diff;
                ans = i;
            }
        }

        return ans;
    }
}
