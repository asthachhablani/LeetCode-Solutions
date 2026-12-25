// Problem: Number of Sub-arrays of Size K and Average Greater Than or Equal to Threshold
// LeetCode: 1343
// Approach: Sliding Window
// Calculate the sum of the first k elements, then slide the window
// by removing the outgoing element and adding the incoming element.
// Count windows whose average is greater than or equal to threshold.
// Time Complexity: O(n)
// Space Complexity: O(1)

class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int sum = 0;
        int count = 0;

        for (int i = 0; i < k; i++) {
            sum += arr[i];
        }

        if ((sum / k) >= threshold) {
            count++;
        }

        for (int i = k; i < arr.length; i++) {
            sum = sum - arr[i - k] + arr[i];

            if ((sum / k) >= threshold) {
                count++;
            }
        }

        return count;
    }
}
