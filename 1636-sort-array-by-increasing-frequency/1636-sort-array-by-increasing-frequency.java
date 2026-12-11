import java.util.*;
class Solution {
    public int[] frequencySort(int[] nums) {
      HashMap<Integer,Integer> h=new HashMap<>();
      for(int n:nums){
        h.put(n,h.getOrDefault(n,0)+1);
      }
      int l=nums.length;
      int result[]=new int[l];
      int index=0;
      while(!h.isEmpty()){
        int min=Integer.MAX_VALUE;
        int keyMin=0;
        for(int i:h.keySet()){
            if(h.get(i)<min||(h.get(i)==min&&i>keyMin)){
                min=h.get(i);
                keyMin=i;
            }
        }
        for(int i=0;i<min;i++){
            result[index++]=keyMin;
        }
        h.remove(keyMin);
      }
      return result;
    }
}