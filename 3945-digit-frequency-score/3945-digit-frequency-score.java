class Solution {
    public int digitFrequencyScore(int n) {
        int sum=0,mul;
        while(n>0){
            int count=0;
           int rev=n%10;
           count++;
           mul=count*rev;
           sum+=mul;
           n/=10;
        }
        return sum;
    }
}