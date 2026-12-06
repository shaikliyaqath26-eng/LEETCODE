import java.util.*;
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
       HashMap<Integer,Integer> h=new HashMap<>();
       for(int n:nums){
          h.put(n,h.getOrDefault(n,0)+1);
       }
       int[] result=new int[k];
       for(int i=0;i<k;i++){
          int max=0;
          int insert=0;
          for(int key:h.keySet()){
             if(h.get(key)>max){
                max=h.get(key);
                insert=key;
             }
          }
          result[i]=insert;
          h.remove(insert);
       }
       return result;
    }
}