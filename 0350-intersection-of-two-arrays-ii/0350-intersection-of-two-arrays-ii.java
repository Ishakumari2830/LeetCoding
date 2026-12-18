class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
     HashMap<Integer, Integer> mpp = new HashMap<>();
     List<Integer> ans = new ArrayList<>();
     for(int num : nums1){
        mpp.put(num , mpp.getOrDefault(num,0) +1);
     }   

     for(int num : nums2){
        if(mpp.containsKey(num) && mpp.get(num) >0 ){
            ans.add(num);
            mpp.put(num , mpp.get(num)-1 );

        }
     }
     int[] res = new int[ans.size()];
     for(int i = 0;i< ans.size() ; i++){
        res[i] = ans.get(i);
     }
     return res;
    }
}