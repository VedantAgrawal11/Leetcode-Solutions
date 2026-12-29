class Solution {
    public int trap(int[] arr) {
        int l = 0;
        int r = arr.length-1;
        int count = 0;
        int leftMax = arr[l];
        int rightMax = arr[r];
        while(l < r) {  
            leftMax = Math.max(leftMax, arr[l]);
            rightMax = Math.max(rightMax, arr[r]);

             count += Math.max(rightMax-arr[r], leftMax-arr[l]);

            if(leftMax < rightMax) l++;
            else r--;
        }

        return count;
    }
}

/*
count = 2
l = 3
lmax = 2
rmax = 2
r = n-5
*/