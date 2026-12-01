import java.util.*;
class Solution {
    public int getMinDistance(int[] nums, int target, int start) {
        int min=Integer.MAX_VALUE;
        int distance;
      for(int i=0;i<nums.length;i++){
         if(nums[i]==target){
            distance=Math.abs(i-start);
         if(distance<min){
            min=distance;
            }
         }
      }     
      return min;   
    }
}