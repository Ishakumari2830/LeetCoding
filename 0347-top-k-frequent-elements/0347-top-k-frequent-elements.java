class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> mpp = new HashMap<>();
        int[] ans = new int[k];
        for(int num : nums){
            mpp.put(num , mpp.getOrDefault(num ,0) +1);
        }
        List<Integer> list= new ArrayList<>(mpp.keySet());
        list.sort((a,b) -> mpp.get(b)- mpp.get(a));
        for(int i = 0; i< k; i++){
            ans[i] = list.get(i);
        }
        return ans;
        
    }
}