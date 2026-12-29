class Solution {
    public boolean isAnagram(String s, String t) {
        Map<Character, Integer> hm1 = new HashMap<>();
        Map<Character, Integer> hm2 = new HashMap<>();
        if(s.length() != t.length()) {
            return false;
        }
        char a;
        char b;
        for(int i = 0; i < s.length(); i++) {
            a = s.charAt(i);
            b = t.charAt(i);
            if(hm1.containsKey(a)) {
                hm1.put(a,hm1.get(a)+1);
            } else {
                hm1.put(a,1);
            }
            if(hm2.containsKey(b)) {
                hm2.put(b,hm2.get(b)+1);
            } else {
                hm2.put(b,1);
            }
        }
        for(int i = 0; i < s.length(); i++) {
            a = s.charAt(i);
            if(!hm1.get(a).equals(hm2.get(a))) {
                return false;
            }
        }
        return true;
    }
}