class Solution {
    public int secondHighest(String s) {
        int max = -1;
        int secMax = -1;
        for(char c : s.toCharArray()){
            if(Character.isDigit(c)){
                int num = c-'0';
                if(num > max){
                    secMax = max;
                    max = num;
                    
                }
                else if(num < max && num > secMax){
                    secMax = num;
                }
            }
        }
        return secMax;
    }
}