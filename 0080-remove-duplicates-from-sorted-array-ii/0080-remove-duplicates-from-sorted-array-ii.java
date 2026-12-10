class Solution {
    public int removeDuplicates(int[] nums) {
        //using hashMap
        int k = 0;
        HashMap<Integer, Integer> mpp = new HashMap<>();
        for(int num : nums){
            int cnt = mpp.getOrDefault(num , 0);
            if(cnt < 2){
                nums[k] = num;
                k++;
                mpp.put(num , cnt +1);
            }
        }
        return k;
    }
}