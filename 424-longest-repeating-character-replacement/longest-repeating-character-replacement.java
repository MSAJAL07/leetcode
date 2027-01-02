class Solution {
    public int characterReplacement(String s, int k) {
        Set<Character> charSet = new HashSet<>();

        for (char c : s.toCharArray()) {
            charSet.add(c);
        }

        int res = 0;

        for (char c : charSet) {
            int l = 0;
            int r = 0;
            int tmp = k;

            while (r < s.length()) {
                if (s.charAt(r) != c) {
                    if (tmp > 0) {
                        tmp--;
                        r++;
                    } else {
                        if (s.charAt(l) != c) {
                            tmp++;
                        }
                        l++;
                    }
                } else {
                    r++;
                }

                res = Math.max(res, r - l);
            }
        }

        return res;
    }
}