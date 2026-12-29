class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        if(piles.length == 1) {
            int a = piles[0] % h;
            if(piles[0]%h == 0) return piles[0]/h;
            return piles[0]/h + 1;
        }
        int l = 1;
        int r = (int) Math.pow(10, 9) + 1;
        int min = Integer.MAX_VALUE;
        while(l <= r) {
            int mid = (r-l)/2 + l;
            if(valid(piles, mid, h)) {
                min = Math.min(min, mid);
                r = mid-1;
                // System.out.printf("r: %d, l: %d, min: %d\n", r, l, min);
            } else {
                l = mid+1;
            }
        }
        return min;
    }

    public static boolean valid(int [] piles, int k, int h) {
        int [] duplicate = Arrays.copyOf(piles, piles.length);
        int n = piles.length;
        int i = 0;
        while(h > 0 && i < piles.length) {
            if(duplicate[i] > k) { 
                int a = duplicate[i] % k;
                duplicate[i] -= a;
                h -= duplicate[i]/k;
                if(a == 0) h++;
            }
            h--;
            duplicate[i] = 0;
            i++;
        }
        return duplicate[n-1] == 0 && h >= 0;
    }
}