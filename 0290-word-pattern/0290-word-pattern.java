class Solution {
    public boolean wordPattern(String pattern, String s) {
        String[] words = s.split(" ");
        if(words.length != pattern.length())return false;
        HashMap<Character, String> mp1 = new HashMap<>();
        HashMap<String, Character> mp2 = new HashMap<>();
        for(int i = 0;i<pattern.length() ; i++){
            char c = pattern.charAt(i);
            String word = words[i];
            if(mp1.containsKey(c)){
                if(!mp1.get(c).equals(word))return false;

            }
            if(mp2.containsKey(word)){
                if(!mp2.get(word).equals(c))return false;

            }
            mp1.put(c,word);
            mp2.put(word,c);
        }
        return true;
    }
}