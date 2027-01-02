class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> seen = new HashSet<>();
        char[] list = s.toCharArray();
        int l = 0;
        int r = 0;
        int res = 0;
        while(r < list.length){
            if(!seen.contains(list[r])){
                seen.add(list[r]);
                res = Math.max(res, seen.size());
            }else{
                while(list[r] != list[l]){
                    seen.remove(list[l]);
                    l++;
                }
                l++;
            }
             r++;
        }
        return res;
    }
}