import java.util.*;
class Solution {
    public int getLeastFrequentDigit(int n) {
        HashMap<Integer,Integer> h=new HashMap<>();
          int temp=n;
          int rev=0;
          while(temp!=0){
            rev=temp%10;
            h.put(rev,h.getOrDefault(rev,0)+1);
            temp/=10;
          }
        int min=Integer.MAX_VALUE;
        int result=-1;
        for(int i:h.keySet()){
            if(h.get(i)<min){
                min=h.get(i);
                result=i;
            }
            else if(h.get(i)==min&&i<result){
                result=i;
            }
        }
        return result;
    }
}