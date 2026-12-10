class Solution {
    public int removeDuplicates(int[] nums) {
        //using hashMap
        // int k = 0;
        // HashMap<Integer, Integer> mpp = new HashMap<>();
        // for(int num : nums){
        //     int cnt = mpp.getOrDefault(num , 0);
        //     if(cnt < 2){
        //         nums[k] = num;
        //         k++;
        //         mpp.put(num , cnt +1);
        //     }
        // }
        // return k;
        //using 2 pointer 
        int k = 0;
        for(int i = 0;i<nums.length ;i++){
            if(i < 2 || nums[i] != nums[k-2]){
                nums[k] = nums[i];
                k++;
            }
        }
        return k;
    }
}