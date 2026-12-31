// Problem: Minimum Difference Between Highest and Lowest of K Scores
// LeetCode: 1984
// Approach: Sorting + Sliding Window (Fixed Size)
// Time Complexity: O(n log n)
// Space Complexity: O(1)

class Solution {
    public int minimumDifference(int[] nums, int k) {
        Arrays.sort(nums);
        int mindif = Integer.MAX_VALUE;
        int left = 0;
        int dif = 0;
        for(int right = 0;right<nums.length;right++){
            dif = nums[right]-nums[left];
            if(right-left+1==k){
                mindif = Math.min(dif,mindif);
                left++;

            }
        }
        return mindif;
    }
}
