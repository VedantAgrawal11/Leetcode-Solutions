class Solution {
    public int lengthOfLastWord(String s) {
        int index = s.length()-1;
        int counter = 0;
        if(s.length() == 1){
            return 1;
        }
        while(s.charAt(index) == ' '){
            index--;
        }
        while(true){
            if(index == -1){
                return counter;
            }
            if(s.charAt(index) == ' '){
                return counter;
            }
            index--;
            counter++;
        }
        
    }
}