import java.util.*;
class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        List<Integer> l=new ArrayList<>();
        int n=nums.length;
        boolean[] b=new boolean[n+1];
        for(int i=0;i<n;i++){
            b[nums[i]]=true;
        }
        for(int i=1;i<=n;i++){
            if(b[i]==false){
                l.add(i);
            }
        }
        return l;
    }
}