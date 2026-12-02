import java.util.*;
class Solution {
    public int maximumProduct(int[] nums) {
        Arrays.sort(nums);
        int n=nums.length;
        int pdt1=nums[n-1]*nums[n-2]*nums[n-3];
        int pdt2=nums[0]*nums[1]*nums[n-1];
        return Math.max(pdt1,pdt2);
    }
}