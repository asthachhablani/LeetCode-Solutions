// Problem: Max Consecutive Ones III
// LeetCode: 1004
// Approach: Sliding Window (Variable Size)
// Time Complexity: O(n)
// Space Complexity: O(1)

class Solution {
    public int longestOnes(int[] nums, int k) {
        int left = 0 ;
        int count = 0;
        int maxlength = 0;
        for(int right = 0 ;right<nums.length;right++){
            if(nums[right]==0){
                count++;
            }
            while(count>k){
               if(nums[left]==0){
                count--;
               }
               left++;
            }
            maxlength = Math.max(maxlength,right-left+1);
        }
        return maxlength;
    }
}
