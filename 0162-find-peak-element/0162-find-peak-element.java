class Solution {
    public int findPeakElement(int[] nums) {
        int l = 0;
        int r  = nums.length-1;
        if(nums.length == 1) return 0;
        if(nums.length == 2) return (nums[0] > nums[1])? 0 : 1;
        if(nums[0] > nums[1]) return 0;
        if(nums[nums.length - 1] > nums[nums.length - 2]) return nums.length-1;
        while(l <= r) {
            int mid = (int)Math.round(((double)(r-l)/2 + l));
            if(mid == nums.length -1 || mid == 0) break;
            if(nums[mid] > nums[mid-1] && nums[mid] > nums[mid+1]) return mid;
            if(nums[mid] < nums[mid+1]) l = mid+1;
            else r = mid-1;
        }
        return (r-l)/2 + l;
    }
}
