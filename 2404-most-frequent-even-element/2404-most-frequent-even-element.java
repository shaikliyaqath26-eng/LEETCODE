import java.util.*;
class Solution {
    public int mostFrequentEven(int[] nums) {
        HashMap<Integer,Integer> h=new HashMap<>();
        for(int n:nums){
            h.put(n,h.getOrDefault(n,0)+1);
        }
        int max=0;
         int min=-1;
         int check;
        for(int i:h.keySet()){
            if(i%2==0){
               check=h.get(i);
            if(check>max){
                max=check;
                min=i;
            }
            else if(check==max&&i<min){
                min=i;
            }
        }
        }
        return min;
    }
}