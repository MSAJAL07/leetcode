class Solution {
    String getSortedString(String str){
        char[] chars = str.toCharArray();
        Arrays.sort(chars);
        return new String(chars);
    }
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for(String str : strs){
            String sorted = getSortedString(str);
            if(map.containsKey(sorted)){
                map.get(sorted).add(str);
            }else{
                List<String> list = new ArrayList<>();
                list.add(str);
                map.put(sorted, list);
            }
        }
        List<List<String>> res = new ArrayList<>();
        for(String str :  map.keySet()){
            res.add(map.get(str));
        }
        return res;
    }
}