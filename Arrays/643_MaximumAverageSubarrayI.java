// Problem: Maximum Average Subarray I
// LeetCode: 643
// Approach: Sliding Window
// Calculate the sum of the first k elements, then slide the window
// by removing the outgoing element and adding the incoming element.
// Track the maximum window sum and return its average.
// Time Complexity: O(n)
// Space Complexity: O(1)

class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int sum = 0;

        for (int i = 0; i < k; i++) {
            sum += nums[i];
        }

        int maxsum = sum;

        for (int i = k; i < nums.length; i++) {
            sum = sum - nums[i - k] + nums[i];
            maxsum = Math.max(maxsum, sum);
        }

        return (double) maxsum / k;
    }
}
