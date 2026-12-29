class Solution {
    public int romanToInt(String s) {
        Map<Character, Integer> numerals = new HashMap<>();
        numerals.put('I', 1);
        numerals.put('V', 5);
        numerals.put('X', 10);
        numerals.put('L', 50);
        numerals.put('C', 100);
        numerals.put('D', 500);
        numerals.put('M', 1000);
        int total = 0;

        for(int i = s.length()-1; i > 0; i--){
            if(numerals.get(s.charAt(i)) > numerals.get(s.charAt(i-1)) ){
                total = total + (numerals.get(s.charAt(i)) - numerals.get(s.charAt(i-1)));
                i--;
            } else {
                total += numerals.get(s.charAt(i));
            }
        } if(s.length() == 1){
            return numerals.get(s.charAt(0));
        }
    
        else if(numerals.get(s.charAt(0)) >= numerals.get(s.charAt(1))){
            total += numerals.get(s.charAt(0));
        }
        return total;
    }
}



