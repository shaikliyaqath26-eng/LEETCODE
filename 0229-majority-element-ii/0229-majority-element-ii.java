import java.util.*;
class Solution {
    public List<Integer> majorityElement(int[] nums) {
       int eligible=nums.length/3;
       HashMap<Integer,Integer> h=new HashMap<>();
       for(int n:nums){
        h.put(n,h.getOrDefault(n,0)+1);
       }
       ArrayList<Integer> result=new ArrayList<>();
       int max=0;
       for(int i:h.keySet()){
          if(h.get(i)>eligible){
            result.add(i);
          }
       }
       return result;
    }
}