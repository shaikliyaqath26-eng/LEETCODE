int smallestIndex(int* nums, int numsSize) {
    int sum=0,rev;
    for(int i=0;i<numsSize;i++){
        sum=0;
        if(nums[i]<10){
            sum+=nums[i];
        }
        else{
            int n=nums[i];
            while(n!=0){
               rev=n%10;
               sum+=rev;
               n/=10; 
            }
        }
        if(sum==i){
            return i;
        }
    }
    return -1;
}