import java.util.*;
class Solution {
    public int firstUniqueFreq(int[] nums) {
        HashMap<Integer,Integer> h=new HashMap<>();
        for(int n:nums){
            h.put(n,h.getOrDefault(n,0)+1);
        }
        HashMap<Integer,Integer> freq=new HashMap<>();
        //int result=-1;
        for(int i:h.keySet()){
            int count=h.get(i);
            freq.put(count,freq.getOrDefault(count,0)+1);
        }
        for(int key:nums){
            int count1=h.get(key);
            if(freq.get(count1)==1){
                return key;
            }
        }
        return -1;
    }
}