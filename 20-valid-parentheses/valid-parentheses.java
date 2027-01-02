class Solution {
    public boolean isValid(String s) {
        Deque<Character> dq = new ArrayDeque<>();
        Map<Character, Character> map = new HashMap<>();
        map.put(')', '(');
        map.put(']', '[');
        map.put('}', '{');
        
        for(char c : s.toCharArray()){
            if(map.containsKey(c)){
                if(dq.isEmpty()) return false;
                char val = map.get(c);
                if(val != dq.pop()) return false;
            }else  dq.push(c);
        }
        
        return dq.isEmpty() ? true : false;
    }
}