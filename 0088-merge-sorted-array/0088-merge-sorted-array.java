class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int [] arr = new int[m+n];
        int a = 0; 
        int b = 0;
        boolean aTrue = true;
        boolean bTrue = true;
        for(int i = 0; i < m+n; i++) {
            if(a >= m) {
                aTrue = false;
            }
            if(b >= n) {
                bTrue = false;
            }
            if(!aTrue && !bTrue) {
                break;
            }
            if(aTrue && bTrue && nums1[a] <= nums2[b]) {
                arr[i] = nums1[a];
                a++;
            } else if(bTrue){
                arr[i] = nums2[b];
                b++;
            } else if(aTrue) {
                arr[i] = nums1[a];
                a++;
            }
        }
        for(int i = 0; i < m+n; i++) {
            nums1[i] = arr[i];
        }
    }
}