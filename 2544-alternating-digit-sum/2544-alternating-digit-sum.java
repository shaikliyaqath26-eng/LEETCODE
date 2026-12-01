class Solution {
    public int alternateDigitSum(int n) {
        int rev=0;
        while(n>0){
             rev=rev*10+n%10;
            n/=10;
        }
        int sum=0;
        int sign=1;
        while(rev>0){
          sum+=(rev%10)*sign;
          sign=-sign;
          rev/=10;
        }
        return sum;
    }
}