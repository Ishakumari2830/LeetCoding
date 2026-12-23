class Solution {
    public int minSteps(String s, String t) {
        int cnt = 0;
        HashMap<Character, Integer> mpp = new HashMap<>();
        for(char c : s.toCharArray()){
            mpp.put(c, mpp.getOrDefault(c,0) +1);
        }
        for(char c: t.toCharArray()){
            if(mpp.containsKey(c) && mpp.get(c) > 0){
                mpp.put(c,mpp.get(c)-1);

            }else {
                cnt++;
            }
        }
        return cnt;

    }
}