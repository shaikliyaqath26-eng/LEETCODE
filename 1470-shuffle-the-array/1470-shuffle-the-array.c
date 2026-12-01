

/**
 * Note: The returned array must be malloced, assume caller calls free().
 */
int* shuffle(int* nums, int numsSize, int n, int* returnSize){
       int left=0;
       int right=n;
       int *result=malloc(sizeof(int)*numsSize);
       int i=0;
       while(left<n){
          result[i]=nums[left];
          i++;
          result[i]=nums[right];
          i++;
          left++;
          right++;
       }
    *returnSize=numsSize;
   return result;
}