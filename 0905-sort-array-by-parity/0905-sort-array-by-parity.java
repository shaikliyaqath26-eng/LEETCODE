class Solution {
    public int[] sortArrayByParity(int[] nums) {
      int right=0;
      int left=nums.length-1;
      while(right<left){
           if(nums[right]%2==0){
             right++;
           }
           else if(nums[left]%2!=0){
            left--;
           }
           else{
            int temp=nums[right];
            nums[right]=nums[left];
            nums[left]=temp;
           }
      }
      return nums;
    }
}