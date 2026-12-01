int firstStableIndex(int* nums, int numsSize, int k) {
    int minRight[numsSize];
    minRight[numsSize - 1] = nums[numsSize - 1];
    for(int i = numsSize - 2; i >= 0; i--) {
        if(nums[i] < minRight[i + 1]) {
            minRight[i] = nums[i];
        }
        else {
            minRight[i] = minRight[i + 1];
        }
    }
    int maxLeft = nums[0];
    for(int i = 0; i < numsSize; i++) {
        if(nums[i] > maxLeft) {
            maxLeft = nums[i];
        }
        if(maxLeft - minRight[i] <= k) {
            return i;
        }
    }
    return -1;
}