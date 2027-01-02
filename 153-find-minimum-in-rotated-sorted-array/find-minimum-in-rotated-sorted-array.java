class Solution {
    public int findMin(int[] nums) {
        int left =0;
        int right = nums.length-1;
        if(nums.length == 1) return nums[0];
        if(nums.length == 2){
            if(nums[0] > nums[1]) return nums[1];
            else return nums[0];
        } 
        while(left <= right){
            int mid = ((right + left) / 2);
            System.out.println(mid);
            boolean bl = mid == 0 || nums[mid-1] > nums[mid];
            boolean br = mid+1 == nums.length || nums[mid+1] > nums[mid];
            if(bl && br) return nums[mid];
            if(nums[mid] > nums[right]) left = mid+1;
            else right = mid;
        }

        return -1;
        
    }
}