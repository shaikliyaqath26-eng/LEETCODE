import java.util.*;
class Solution {
    public int maxFrequencyElements(int[] nums) {
        HashMap<Integer,Integer> h=new HashMap<>();
        for(int n:nums){
            h.put(n,h.getOrDefault(n,0)+1);
        }
        int max=0;
        int sum=0;
        for(int i:h.keySet()){
            if(h.get(i)>max){
                max=h.get(i);
            }
        }
        for(int i:h.keySet()){
            if(h.get(i)==max){
                sum+=h.get(i);
            }
        }
        return sum;
    }
}