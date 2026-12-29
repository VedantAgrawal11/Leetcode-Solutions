class Solution {
    public int numOfUnplacedFruits(int[] fruits, int[] baskets) {
        int remaining = baskets.length;
        for(int i = 0; i < fruits.length; i++){
            for(int j = 0; j < baskets.length; j++){
                if(baskets[j] >= fruits[i] && baskets[j] != -1){
                    baskets[j] = -1;
                    remaining--;
                    break;
                }
                
                
            }
        }
        return remaining;
    }
}