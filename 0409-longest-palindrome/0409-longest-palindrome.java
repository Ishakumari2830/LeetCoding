class Solution {
    public int longestPalindrome(String s) {
        HashMap<Character, Integer> mpp = new HashMap<>();
        for(char c : s.toCharArray()){
            mpp.put(c , mpp.getOrDefault(c,0)+1);
        
        }
        int cnt = 0;
        boolean oddFound = false;
     
        for(int freq : mpp.values()){
            if(freq % 2 == 0){
                cnt += freq;
            }
            else {
                cnt += freq -1;
                oddFound = true;
            }
           
        }
        if(oddFound)cnt++;
        return cnt ;

    }
}