// Problem: Max Consecutive Ones
// LeetCode: 485
// Approach: Traverse the array and count consecutive 1s.
// Reset the count whenever 0 is encountered and update the maximum count.
// Time Complexity: O(n)
// Space Complexity: O(1)

class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int max = 0;
        int sum = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 1) {
                sum = sum + nums[i];
            }

            if (sum > max) {
                max = sum;
            }

            if (nums[i] == 0) {
                sum = 0;
            }
        }

        return max;
    }
}
