class Solution {
    public int mySqrt(int x) {
        int min = 0; 
        int max = x;
        int n = (max+min)/2; 
        long square = (long) n * n;
        boolean found = false;
        if(x == 1){
            return 1;
        }
        while(true){
            n = (max+min)/2; 
            square = (long) n * n;
            if(square > x){
                max = n;
            } else if(square < x){
                min = n;
            } else if(square == x){
                return n;
            } 
            if(max-min == 1){
                return min;
            }
        }
    }
}