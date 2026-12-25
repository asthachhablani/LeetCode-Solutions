// Problem: Backspace String Compare
// LeetCode: 844
// Approach: Use StringBuilder to simulate the backspace operation.
// Append normal characters and delete the last character whenever '#' is encountered.
// Finally, compare both processed strings.
// Time Complexity: O(n + m)
// Space Complexity: O(n + m)

class Solution {
    public boolean backspaceCompare(String s, String t) {
        StringBuilder st1 = new StringBuilder();
        StringBuilder st2 = new StringBuilder();

        int i = 0;
        int j = 0;

        while (i < s.length()) {
            if (s.charAt(i) == '#') {
                if (st1.length() > 0) {
                    st1 = st1.deleteCharAt(st1.length() - 1);
                }
            }
            else {
                st1 = st1.append(s.charAt(i));
            }
            i++;
        }

        while (j < t.length()) {
            if (t.charAt(j) == '#') {
                if (st2.length() > 0) {
                    st2 = st2.deleteCharAt(st2.length() - 1);
                }
            }
            else {
                st2 = st2.append(t.charAt(j));
            }
            j++;
        }

        if (st1.toString().equals(st2.toString())) {
            return true;
        }

        return false;
    }
}
