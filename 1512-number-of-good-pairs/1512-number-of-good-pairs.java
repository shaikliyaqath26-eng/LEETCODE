import java.util.*;
class Solution {
    public int numIdenticalPairs(int[] nums) {
        HashMap<Integer,Integer> h=new HashMap<>();
        for(int n:nums){
            h.put(n,h.getOrDefault(n,0)+1);
        }
        int count=0;
        for(int i:h.keySet()){
          int result=h.get(i);
          count+=(result*(result-1))/2;
        }
        return count;
    }
}