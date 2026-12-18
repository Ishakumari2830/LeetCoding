class Solution {
    public int numJewelsInStones(String jewels, String stones) {
        HashSet<Character> st = new HashSet<>();
        int cnt = 0;
        for(char c : jewels.toCharArray()){
            st.add(c);
        }
        for(char c : stones.toCharArray()){
            if(st.contains(c))cnt++;
        }
        return cnt;
    }
}