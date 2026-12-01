import java.util.*;
class Solution {
    public int sumOfUnique(int[] nums) {
        HashMap<Integer,Integer> h=new HashMap<>();
        for(int n:nums){
            h.put(n,h.getOrDefault(n,0)+1);
        }
        int sum=0;
        for(int key:h.keySet()){
            if(h.get(key)==1){
               sum+=key;
            }
        }
        return sum;
    }
}