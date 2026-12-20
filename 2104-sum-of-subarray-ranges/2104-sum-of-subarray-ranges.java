import java.util.*;

class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;

        return sumMax(nums) - sumMin(nums);
    }

    private long sumMax(int[] nums) {
        int n = nums.length;
        int[] st = new int[n];
        int top = -1;
        long ans = 0;

        for (int i = 0; i <= n; i++) {
            while (top >= 0 &&
                   (i == n || nums[st[top]] < nums[i])) {

                int mid = st[top--];
                int left = top >= 0 ? st[top] : -1;

                long count = (long)(mid - left) * (i - mid);
                ans += count * nums[mid];
            }

            if (i < n) st[++top] = i;
        }

        return ans;
    }

    private long sumMin(int[] nums) {
        int n = nums.length;
        int[] st = new int[n];
        int top = -1;
        long ans = 0;

        for (int i = 0; i <= n; i++) {
            while (top >= 0 &&
                   (i == n || nums[st[top]] > nums[i])) {

                int mid = st[top--];
                int left = top >= 0 ? st[top] : -1;

                long count = (long)(mid - left) * (i - mid);
                ans += count * nums[mid];
            }

            if (i < n) st[++top] = i;
        }

        return ans;
    }
}