class Solution {
    public void reverse(char[] ch, int i , int j){
        while(i < j){
           
            char temp = ch[i];
            ch[i] = ch[j];
            ch[j] = temp;
            i++;
            j--;
        }
    }
    public String reverseWords(String s) {
        char[] ch = s.toCharArray();
        reverse(ch, 0, ch.length -1);
        int n = ch.length;
        int start = 0;
        for(int i = 0;i<=n ; i++){
            if(i== n || ch[i] == ' '){
                reverse(ch,start , i-1);
                start = i + 1;
            }


        }

        return new String(ch).trim().replaceAll("\\s+", " ");
    }
}