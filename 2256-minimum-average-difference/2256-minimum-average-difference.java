
class Solution {
    public int minimumAverageDifference(int[] nums) {
        long totalSum = 0;

        for (int num : nums) {
            totalSum += num;
        }

        long prefixSum = 0;
        long minDiff = Long.MAX_VALUE;
        int answer = 0;

        for (int i = 0; i < nums.length; i++) {
            prefixSum += nums[i];

            long leftAvg = prefixSum / (i + 1);

            long rightSum = totalSum - prefixSum;
            int rightCount = nums.length - i - 1;

            long rightAvg = (rightCount == 0)
                    ? 0
                    : rightSum / rightCount;

            long diff = Math.abs(leftAvg - rightAvg);

            if (diff < minDiff) {
                minDiff = diff;
                answer = i;
            }
        }

        return answer;
    }
}
