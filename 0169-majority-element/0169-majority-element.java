class Solution {
    public int majorityElement(int[] nums) {
        Arrays.sort(nums);
        int count = 0;
        int a = nums[0];
        for(int i = 0; i < nums.length; i++) {
            if(count > nums.length/2) {
                return a;
            }
            if(nums[i] != a) {
                a = nums[i];
                count = 1;
            } else {
                count++;
            }
        }
        return a;
    }
}