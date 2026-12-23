class Solution {
    public void reverse(char[] ch , int i , int j){
        
        //int n = j.length();
        while(i < j ){
            char temp = ch[i];
            ch[i]= ch[j];
            ch[j] = temp;
            i++;
            j--;

        }
    }
    public String reverseStr(String s, int k) {
        char[] ch = s.toCharArray();
        int n = ch.length;

        for (int i = 0; i < n; i += 2 * k) {

            int j = Math.min(i + k - 1, n - 1);

            reverse(ch, i, j);
        }

        return new String(ch);
    }
}