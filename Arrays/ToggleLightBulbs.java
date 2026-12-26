// Problem: Toggle Light Bulbs
// Approach: Sorting + Counting Frequency
// Time Complexity: O(n log n)
// Space Complexity: O(n)

class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Collections.sort(bulbs);

        int i = 0;
        ArrayList<Integer> list = new ArrayList<>();

        while(i < bulbs.size()) {
            int count = 1;

            while(i + 1 < bulbs.size() &&
                  bulbs.get(i).equals(bulbs.get(i+1))) {
                count++;
                i++;
            }

            if(count % 2 != 0) {
                list.add(bulbs.get(i));
            }

            i++;
        }

        return list;
    }
}
