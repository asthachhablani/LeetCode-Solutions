// Problem: Minimum Recolors to Get K Consecutive Black Blocks
// LeetCode: 2379
// Approach: Sliding Window (Fixed Size)
// Time Complexity: O(n)
// Space Complexity: O(1)

class Solution {
    public int minimumRecolors(String blocks, int k) {
        int left =0;
        int count = 0;
        int minlength = k;
        for(int right = 0;right<blocks.length();right++){
            if(blocks.charAt(right)=='W'){
                count++;
            }
            if(right-left+1==k){
                minlength = Math.min(minlength,count);
                if(blocks.charAt(left)=='W'){
                    count--;
                }
                left++;
            }

        }
        return minlength;
    }
}
