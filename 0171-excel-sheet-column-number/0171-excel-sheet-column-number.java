class Solution {
    public int titleToNumber(String columnTitle) {
       int len = columnTitle.length();
       int ans = 0;
        for(int i = 0;i< len ; i++){
          int val = columnTitle.charAt(i)- 'A' +1;
           ans = 26* ans + val;
        }
        return ans;
    }
}