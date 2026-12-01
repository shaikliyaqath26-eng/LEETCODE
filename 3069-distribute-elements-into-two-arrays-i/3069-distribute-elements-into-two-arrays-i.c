int* resultArray(int* nums, int numsSize, int* returnSize) {
    int arr1[50];
    int arr2[50],n1=0,n2=0;
    arr1[n1++]=nums[0];
    arr2[n2++]=nums[1];
    for(int i=2;i<numsSize;i++){
        if(arr1[n1-1]>arr2[n2-1]){
            arr1[n1++]=nums[i];
        }
        else{
            arr2[n2++]=nums[i];
        }
    }
    int *result=(int *)malloc(numsSize*sizeof(int));
    int k=0;
    for(int i=0;i<n1;i++){
        result[k++]=arr1[i];
    }
    for(int i=0;i<n2;i++){
        result[k++]=arr2[i];
    }
    *returnSize=numsSize;
    return result;
}