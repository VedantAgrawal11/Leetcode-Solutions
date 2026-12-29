class Solution {
    public int searchInsert(int[] nums, int target) {
        if(nums.length == 0) {
            return 0;
        } 
        if(nums.length == 1) {
            if(target > nums[0]) {
                return 1;
            }
            return 0;
        }
        int a = 0 ;
        int b = nums.length-1;
        int mid = (a+b)/2;

        while(true) {
            if(target == nums[a]) {

                return a;
            } else if(target == nums[b]) {

                return b;
            }
            if(target > nums[b]) {
                return b+1;
            } else if(target < nums[a]) {
                return a;
            } else if(target == nums[mid]) {
                return mid;
            }
            if(target > nums[mid]) {

                a = mid;
            } else if(target < nums[mid]) {

                b = mid;
            } 
            if(b-a <= 1) {
                return b;
            }
            mid = (a+b)/2;
        }
    }
}