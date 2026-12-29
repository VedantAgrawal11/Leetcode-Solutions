class Solution {
    public int maxArea(int[] height) {
        int a = 0;
        int b = height.length -1;
        int max = 0;
        int cur;
        while(a < b) {
            cur = (b-a) * Math.min(height[a], height[b]);
            max = Math.max(cur, max);
            if(height[a] <= height[b]) {
                a++;
            } else {
                b--;
            }
        }
        return max;
    }
}