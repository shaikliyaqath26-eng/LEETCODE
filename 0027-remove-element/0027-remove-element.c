int removeElement(int* nums, int numsSize, int val) {
    int k=0,count=0;
    for(int  i=0;i<numsSize;i++){
       if(nums[i]==val){
         continue;
       }
      if(nums[i]!=val){
        nums[k]=nums[i];
        k++;
    }
    }
    return k;
}