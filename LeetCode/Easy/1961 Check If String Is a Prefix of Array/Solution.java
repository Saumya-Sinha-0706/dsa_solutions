class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int count = s.length();
            for(String word: words){
                for(int j=o; j<word.length(); j++)
            }
        String str = String.join("",words);
        return (s.equals(str.substring(0,s.length())));
    }
}