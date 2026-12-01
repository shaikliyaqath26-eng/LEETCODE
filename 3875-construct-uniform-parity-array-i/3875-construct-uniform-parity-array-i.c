bool uniformArray(int* nums1, int nums1Size) {
   int odd=0;
   for(int i=0;i<nums1Size;i++){
      if(nums1[i]%2==0){
        odd=1;
        break;
      }
   }
   return true;
}