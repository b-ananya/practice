class Solution {
    public List<Integer> findAnagrams(String s, String p) {

        int n = s.length();
        int m = p.length();

        if (m > n) {
            return new ArrayList<>();
        }

        List<Integer> res = new ArrayList<>();

        int[] pCount = new int[26];
        int[] sCount = new int[26];

        // window size: length of p
        for (int i = 0; i < m; i++) {
            pCount[p.charAt(i) - 'a']++;
            sCount[s.charAt(i) - 'a']++;
        }

        // if match == 26, anagram found
        int match = 0;
        for (int i = 0; i < 26; i++) {
            if (pCount[i] == sCount[i]) {
                match++;
            }
        }
        if (match == 26) {
            res.add(0);
        }

        int left = 0;
        for (int right = m; right < n; right++) {
            int c = s.charAt(left) - 'a';
            
            // move left up by 1
            if (sCount[c] == pCount[c]) {
                match--;
            }
            sCount[c]--;
            left++;
            if (sCount[c] == pCount[c]) {
                match++;
            }

            // move right up by 1
            c = s.charAt(right) - 'a';
            if (sCount[c] == pCount[c]) {
                match--;
            }
            sCount[c]++;
            if (sCount[c] == pCount[c]) {
                match++;
            }

            // check if new window is an anagram
            if (match == 26) {
                res.add(left);
            }
        }

        return res;
    }
}
