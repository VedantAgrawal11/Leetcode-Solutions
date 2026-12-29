class Solution {
    public boolean isPalindrome(int x) {
        int len = 0;
        int y = x;
        int n = x;
        
        if(x < 0){
            return false; 
        }


        while(y != 0){
            y = y/10;
            len++;
        }

        if(len == 1){
            return true;
        }
        int [] arr = new int[len]; 
        int first = 0; 
        int last = len-1;


        for(int i = 0; i < len; i++){
            arr[i] = n%10;
            n = n/10;
        }


        for(int j = 0; j < len; j++ ){
            if(arr[first] != arr[last]){
                return false;
            } else {
                first++;
                last--;
            }    
        }
        return true;
    }
}