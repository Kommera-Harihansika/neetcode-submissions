class Solution {
    public int characterReplacement(String s, int k) {
        Map<Character, Integer> freq = new HashMap<>();

        int l = 0;
        int maxFreq = 0;
        int m = 0;

        for (int r = 0; r < s.length(); r++) {

            char ch = s.charAt(r);

            freq.put(ch, freq.getOrDefault(ch, 0) + 1);

            maxFreq = Math.max(maxFreq, freq.get(ch));

            while ((r - l + 1) - maxFreq > k) {

                char left = s.charAt(l);

                freq.put(left, freq.get(left) - 1);

                l++;
            }

            m = Math.max(m, r - l + 1);
        }

        return m;
    }
}
