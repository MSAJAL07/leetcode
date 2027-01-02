class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length == 0) return 0;
        Set<Integer> set = new HashSet<>();
        for(int i = 0; i<nums.length; ++i){
            set.add(nums[i]);
        }
        List<Integer> list = new ArrayList<>(set);
        int lcs = 1;;
        int count  = 1;
        for(int num : set){
            if(!set.contains(num-1)){
                while(set.contains(num+1)){
                    num++;
                    count++;
                    lcs = Math.max(lcs, count);
                }
            }
            count = 1;  
        }
        return lcs;
        
    }
}