int sumOfSquares(int* nums, int numsSize) {
    int n=numsSize;
    int sum=0;
    for(int i=0;i<n;i++){
        if(n%(i+1)==0){
            int square=nums[i]*nums[i];
            sum+=square;
        }
    }
    return sum;
}