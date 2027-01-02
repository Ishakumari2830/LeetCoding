class Solution {
    public int secondHighest(String s) {
        int max = 0;
       TreeSet<Integer> st = new TreeSet<>();
        for(char c : s.toCharArray()){
            if(Character.isDigit(c)){
                st.add(c-'0');
            }
            
        }
        if(st.size() < 2)return -1;
        return st.lower(st.last());
    }
}