class Solution {
    public int[] productExceptSelf(int[] nums) {
        int runningSum  = 1;
        int zeroCount = 0;
        for(int i = 0; i < nums.length; ++i){
            if(nums[i] != 0){
                runningSum = runningSum * nums[i];

            }else zeroCount += 1;
        }
        int[] res = new int[nums.length];
        for(int i = 0; i < nums.length; ++i){
            if(zeroCount == 0){
                res[i] = runningSum / nums[i];
            }else if(zeroCount == 1){
                if(nums[i] == 0) res[i] = runningSum;
                else res[i] = 0;
            }else res[i] = 0;
        }
        return res;
        
    }
}