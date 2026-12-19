class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> ds = new ArrayList<>();
        HashSet<Integer> st = new HashSet<>();
        for(int num : nums2){
            st.add(num);
        }
        for(int num : nums1 ){
            if(!st.contains(num) && !ds.contains(num))ds.add(num);
        }
        ans.add(ds);
         ds = new ArrayList<>(); // Create a new list
        st.clear();

        for(int num : nums1){
            st.add(num);
        }
        for(int num : nums2 ){
            if(!st.contains(num) && !ds.contains(num))ds.add(num);
        }
        ans.add(ds);
        return ans;
    }
}