// Problem: Minimum Swaps
// Approach: Use Two Pointers to find zeros on the left and non-zero elements on the right.
// Count the swaps required to move all zeros to the end of the array.
// Time Complexity: O(n)
// Space Complexity: O(1)

class Solution {
    public int minimumSwaps(int[] nums) {
        int j = nums.length - 1;
        int i = 0;
        int count = 0;

        while (i < j) {
            if (nums[i] == 0 && nums[j] != 0) {
                count++;
                j--;
                i++;
            }
            else if (nums[i] == 0 && nums[j] == 0) {
                j--;
            }
            else if (nums[i] != 0 && nums[j] == 0) {
                i++;
            }
            else if (nums[i] != 0 && nums[j] != 0) {
                i++;
            }
        }

        return count;
    }
}
