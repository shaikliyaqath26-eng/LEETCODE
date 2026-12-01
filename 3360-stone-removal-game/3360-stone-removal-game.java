class Solution {
    public boolean canAliceWin(int n) {
        if(n<10){
            return false;
        }
      //  boolean Alice=true;
        int stones=10;
        int count=0;
        while(n>=stones&&stones>0){
            n-=stones;
            stones--;
            count++;
        }
        if(count%2==1){
            return true;
        }
        return false;
    }
}