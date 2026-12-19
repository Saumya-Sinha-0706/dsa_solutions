class Solution {
    public boolean isPrefixString(String s, String[] words) {
        i
        String str = String.join("",words);
        return (s.equals(str.substring(0,s.length())));
    }
}