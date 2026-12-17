class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> ans = new ArrayList<>();
        int n = nums.length;
        int candidate1 = 0, candidate2= 0;
        int cnt1 = 0, cnt2 = 0;
        for(int num : nums){
        if(num == candidate1)cnt1++;
        else if(num == candidate2)cnt2++;
        else if(cnt1 == 0){
            candidate1 = num;
            cnt1++;
        
        }
        else if(cnt2 == 0){
            candidate2 = num;
            cnt2++;
        }
        else{
            cnt1--;
            cnt2--;
        }
        }
        cnt1= 0;cnt2 = 0;

        for(int num : nums){
            if(num == candidate1)cnt1++;
            else if(num == candidate2)cnt2++;

            

        }
        if(cnt1 > (n/3)){
            ans.add(candidate1);
        }
        if(cnt2 > (n/3)){
            ans.add(candidate2);
        }

        return ans;

    }
}