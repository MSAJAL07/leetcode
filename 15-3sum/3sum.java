class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        Set<List<Integer>> seen =   new HashSet<>();
        for(int i = 0; i< nums.length-2; ++i){
            int target = -nums[i]; 
            Map<Integer, Integer> map = new HashMap<>();
            for (int j = i+1; j<nums.length; ++j){
                if(map.containsKey(nums[j])){
                    List<Integer> list = new ArrayList<>();
                    list.add(nums[i]);
                    list.add(nums[j]);
                    list.add(map.get(nums[j]));
                    Collections.sort(list);
                    if(!seen.contains(list)){ 
                        res.add(list);
                        seen.add(list);
                    }
                }else{
                    map.put(target - nums[j], nums[j]);
                }

            }
        }
        return res;
        
    }
}