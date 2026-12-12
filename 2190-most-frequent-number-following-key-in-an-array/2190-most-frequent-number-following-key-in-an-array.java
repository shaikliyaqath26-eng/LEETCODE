import java.util.*;
class Solution {
    public int mostFrequent(int[] nums, int key) {
        HashMap<Integer,Integer> h=new HashMap<>();
        for(int i=0;i<nums.length-1;i++){
            if(nums[i]==key){
                h.put(nums[i+1],h.getOrDefault(nums[i+1],0)+1);
            }
        }
        int target=0;
        int max=0;
        for(int i:h.keySet()){
            if(h.get(i)>max){
               max=h.get(i);
               target=i;
            }
        }
        return target;
    }
}