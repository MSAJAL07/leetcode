class Solution {

    public String minWindow(String s, String t) {
        if(s.length() < t.length()) return "";

        Map<Character, Integer> map = new HashMap<>();
        Map<Character, Integer> window = new HashMap<>();

        for(char c : t.toCharArray())
            map.put(c, map.getOrDefault(c, 0) + 1);

        int l =0;
        int r =0;
        int[] res = {-1, -1};
        int resLen = Integer.MAX_VALUE;

        int have = 0;
        int need = map.size();

        while(r < s.length()){
            char cr =  s.charAt(r);
            window.put(cr, window.getOrDefault(cr, 0) + 1);

            if(map.containsKey(cr) && window.get(cr).equals(map.get(cr))){
                 have ++;
            }            
            while(have == need){

                if(r-l+1 < resLen){
                    res[0] =l;
                    res[1] = r;
                    resLen = r-l+1;
                }
                    

                char c = s.charAt(l);

                window.put(c, window.getOrDefault(c, 0) -1);

                if(map.containsKey(c) && window.get(c) < map.get(c)){
                     have--;
                }
                l++;
            }
            r++;

        }
        return resLen == Integer.MAX_VALUE ? "" : s.substring(res[0], res[1]+1);
        
    }
}