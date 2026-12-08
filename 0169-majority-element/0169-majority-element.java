import java.util.*;
class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer> h=new HashMap<>();
        for(int n:nums){
            h.put(n,h.getOrDefault(n,0)+1);
        }
        int max=0;
        int result=-1;
        for(int i:h.keySet()){
            if(h.get(i)>max){
               max=h.get(i);
               result=i;
            }
        }
        return result;
    }
}