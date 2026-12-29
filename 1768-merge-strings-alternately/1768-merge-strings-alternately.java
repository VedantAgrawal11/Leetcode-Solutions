class Solution {
    public String mergeAlternately(String word1, String word2) {
        String ret = "";
        int i = 0;
        for(; i < Math.min(word1.length(), word2.length()); i++) {
            ret += word1.charAt(i);
            ret += word2.charAt(i);
        }
        for(; i < word1.length(); i++) {
            ret += word1.charAt(i);
        }
        for(; i < word2.length(); i++) {
            ret += word2.charAt(i);
        }
        return ret;
    }
}