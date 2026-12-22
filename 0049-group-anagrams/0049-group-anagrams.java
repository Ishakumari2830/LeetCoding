class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> ans = new ArrayList<>();
        HashMap<String , List<String>> mpp = new HashMap<>();
        
        for(String word : strs){
           char[] ch = word.toCharArray();
           Arrays.sort(ch);
           String sorted = new String(ch);
            if(!mpp.containsKey(sorted)){
                mpp.put(sorted, new ArrayList<>());
            }
            mpp.get(sorted).add(word);

        }
        ans.addAll(mpp.values());
        return ans;

    }
}