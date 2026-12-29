class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        if(piles.length == 1) {
            if(piles[0]%h == 0) return piles[0]/h;
            return piles[0]/h + 1;
        }
        int max = 0;
        for(int i = 0; i < piles.length; i++) {
            max = Math.max(piles[i], max);
        }

        int l = 1;
        int r = (int) Math.pow(10, 9) + 1;
        int min = max;
        while(l <= r) {
            int mid = (r-l)/2 + l;
            if(valid(piles, mid, h)) {
                min = Math.min(min, mid);
                r = mid-1;
            } else {
                l = mid+1;
            }
        }
        return min;
    }

    public static boolean valid(int [] piles, int k, int h) {
        int n = piles.length;
        int i = 0;
        while(i < piles.length) {
            if(h < 0) return false;
            int x = piles[i];
            if(x > k) { 
                if(x % k == 0) h++;
                x -= x % k;
                h -= x/k;
            }
            h--;
            i++;
        }
        return h >= 0;
    }
}