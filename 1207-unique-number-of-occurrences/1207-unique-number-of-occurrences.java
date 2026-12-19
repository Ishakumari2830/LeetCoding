class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        HashMap<Integer, Integer> mp = new HashMap<>();
        HashSet<Integer> st = new HashSet<>();
        for(int num : arr){
            mp.put(num , mp.getOrDefault(num,0)+1);
        }
        for(int freq : mp.values()){
            st.add(freq);
        }
        return mp.size()==st.size();
    }
}