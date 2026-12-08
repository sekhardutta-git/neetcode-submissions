class Solution {
    public int lengthOfLongestSubstring(String s) {
        if (s == null || s.isEmpty()) return 0;

        Map<Character, Integer> indexMap = new HashMap<>();

        int start = 0;
        int max = 1;

        for (int pos = 0; pos < s.length(); pos++) {
            char ch = s.charAt(pos);

            if (indexMap.containsKey(ch)) {
                start = Math.max(start, indexMap.get(ch)+1);
            }

            indexMap.put(ch, pos);

            max = Math.max(max, pos - start +1);
        }

        return max;
    }
}

