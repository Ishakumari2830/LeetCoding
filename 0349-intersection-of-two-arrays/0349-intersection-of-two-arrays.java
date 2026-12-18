class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashSet<Integer> st = new HashSet<>();
        List<Integer> ans = new ArrayList<>();
        for(int num : nums1){
            st.add(num);
        }
        for(int num : nums2){
            if(st.remove(num)){
                ans.add(num);
            }
        }

        int[] res = new int[ans.size()];
        for(int i = 0;i<ans.size() ; i++){
            res[i] = ans.get(i);
        }

        return res;
    }
}