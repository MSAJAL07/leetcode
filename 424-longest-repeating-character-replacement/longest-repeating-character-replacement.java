class Solution {
    public int characterReplacement(String s, int k) {
        HashSet<Character> charSet = new HashSet<>();
        for(char c : s.toCharArray()){
            charSet.add(c);
        }
        int res =0;
        for(char c : charSet){
           int l=0;
           int r =0;
           int tmp = k;
           while( r < s.length()){
            if(c == s.charAt(r)){ 
                res = Math.max(res, r-l+1);
                r++;
            }else{
                if(tmp > 0){ 
                    tmp--;
                    res = Math.max(res,  r-l+1);
                    r++;
                }
                else{
                    if(c != s.charAt(l)) tmp++;
                    l++;
                }
            }
           }
        }



        // char[] chars = s.toCharArray();
        // int res = 1;
        // for(int l=0; l < chars.length-1; ++l){
        //     int tmp = k;
        //     int r = l+1;
        //     int count = 1;
        //     while(tmp > 0 || chars[l] == chars[r] ){
        //         if(chars[l] != chars[r]) tmp--;
        //         r++;
        //         count ++;
        //         res = Math.max(res, count);
        //         if(r == chars.length) return res;
        //     }
        // }
        return res;
        
    }
}