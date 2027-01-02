class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> seen = new HashSet<>();
        char[] list = s.toCharArray();
        int l = 0;
        int r = 0;
        int res = 0;
        while(r < list.length){
            while(seen.contains(list[r])){
                seen.remove(list[l]);
                l++;
            }
            seen.add(list[r]);
            res = Math.max(res, seen.size());
            r++;
        }
        return res;
    }
}