class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        // List<Integer> arr = new ArrayList<>();
        // HashMap<Integer, Integer> mpp = new HashMap<>();
        // for(int i = 0;i<nums.length;i++){
        //     mpp.put(nums[i],mpp.getOrDefault(nums[i],0)+1);
        // }
        //   for (Map.Entry<Integer, Integer> entry : mpp.entrySet()) {
        //     if (entry.getValue() == 2) { 
        //         arr.add(entry.getKey());
        //     }
        // }
        // return arr;
        //optimal : Index Marking

        List<Integer> ans = new ArrayList<>();
        for(int i = 0;i< nums.length ; i++){
            int ind = Math.abs(nums[i]) -1;
            if(nums[ind] < 0){
                ans.add(Math.abs(nums[i]));
            }
            else {
                nums[ind] = -nums[ind];
            }
        }
        return ans;

    }
}