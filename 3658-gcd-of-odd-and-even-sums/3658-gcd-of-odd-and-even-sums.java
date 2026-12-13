class Solution {
    public int gdc(int a , int b){
        while(b != 0){
            int temp = a % b;
            a=b;
            b= temp;
        }
        return a;
    }
    public int gcdOfOddEvenSums(int n) {
        int sumOdd = 0;
        int sumEven = 0;
        int i = 1, j = 2;
        int cnt = 0;
        while (cnt != n){
          sumOdd += i;
          sumEven += j;
          i+=2;
          j+=2;
          cnt++;
         }
         return gdc(sumOdd , sumEven);
       
    }
}