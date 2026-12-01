class Solution {
    public boolean checkGoodInteger(int n) {
        int dsum=0,ssum=0,total=0;
        while(n!=0){
            int rev=n%10;
            dsum+=rev;
            ssum+=rev*rev;
            n/=10;
            total=ssum-dsum;
        }
        if(total>=50){
            return true;
        }
        return false;
    }
}