class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int [] prefix = new int[n+1];
        int [] suffix = new int[n+1];
        int preProduct = 1;
        int sufProduct = 1;
        int [] answer = new int[n];
        prefix[0] = 1;
        suffix[n] = 1;
        for(int i = 0; i < n; i++) {
            preProduct *= nums[i];
            sufProduct *= nums[n-i-1];
            prefix[i+1] = preProduct;
            suffix[n-i-1] = sufProduct;
        }
        for(int i = 0; i < n; i++) {
            answer[i] = prefix[i] * suffix[i+1];
        }
        return answer;
    }
}