class Solution {
    public int countCharacters(String[] words, String chars) {
        int cnt = 0;
        HashMap<Character , Integer> mpp = new HashMap<>();
        for(char c: chars.toCharArray()){
            mpp.put(c , mpp.getOrDefault(c,0)+1);
        }
        for(String word : words){
            boolean isGood = true;
            HashMap<Character, Integer> temp = new HashMap<>(mpp);
            for(char c : word.toCharArray()){
                if(!temp.containsKey(c) || temp.get(c) == 0) {
                    isGood = false;
                    break;
                }

                temp.put(c, temp.get(c) - 1);
            }

            if(isGood) {
                cnt += word.length();
            }
        }

        return cnt;
    }
}