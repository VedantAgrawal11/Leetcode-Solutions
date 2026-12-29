class Solution {
    public int search(int[] nums, int target) {
        int lo = 0;
        int hi = nums.length-1;
        int mid = (lo + hi)/2; 
        while(lo < hi && hi-lo > 1) {
            mid = (lo + hi)/2;
            if(nums[mid] == target) {
                return mid;
            } else if(nums[mid] < target) {
                lo = mid;
            } else {
                hi = mid;
            }
        }
        if(nums[lo] == target) return lo;
        if(nums[hi] == target) return hi;
        return -1;
    }
}
