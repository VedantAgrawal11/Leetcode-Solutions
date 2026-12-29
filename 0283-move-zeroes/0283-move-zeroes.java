class Solution {
    public void moveZeroes(int[] nums) {
        int a = 0;
        int b = 1;
        while(b < nums.length && a < nums.length) {
            if(nums[a] == 0 && nums[b] != 0 && b > a) {
                int temp = nums[a];
                nums[a] = nums[b];
                nums[b] = temp;
            }
            if(nums[b] == 0) {
                b++;
            }
            if(nums[a] != 0) {
                a++;
            }
            if(b <= a) {
                b = a+1;
            }
        }
    }
}