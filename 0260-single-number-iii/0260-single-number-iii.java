import java.util.*;
class Solution {
    public int[] singleNumber(int[] nums) {
        HashMap<Integer,Integer> h=new HashMap<>();
        for(int n:nums){
            h.put(n,h.getOrDefault(n,0)+1);
        }
        int[] result=new int[2];
        int index=0;
        for(int i:h.keySet()){
            if(h.get(i)==1){
               result[index++]=i;
            }
        }
        return result;
    }
}