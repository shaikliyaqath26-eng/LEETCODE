import java.util.*;
class Solution {
    public String reverseVowels(String s) {
        char[] c=s.toCharArray();
        int left=0;
        int right=c.length-1;
        char temp;
        while(left<right){
            if(!(c[left]=='a'||c[left]=='e'||c[left]=='i'||c[left]=='o'||c[left]=='u'||c[left]=='A'||c[left]=='E'||c[left]=='I'||c[left]=='O'||c[left]=='U')){
                left++;
            }
            else if(!(c[right]=='a'||c[right]=='e'||c[right]=='i'||c[right]=='o'||c[right]=='u'||c[right]=='A'||c[right]=='E'||c[right]=='I'||c[right]=='O'||c[right]=='U')){
                right--;
            }
            else{
                temp=c[left];
                c[left]=c[right];
                c[right]=temp;
                left++;
            right--;
            }
        }
        return new String(c);
    }
}
/*we can write this if(!"aeiouAEIOU".contains(String.valueOf(c[left]))){
     left++;
}
  else if("aeiouAEIOU".contains(String.valueOf(c[right]))){
   right--;
  }*/