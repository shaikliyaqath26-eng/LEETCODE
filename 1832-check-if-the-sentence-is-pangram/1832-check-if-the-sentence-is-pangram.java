import java.util.*;
class Solution {
    public boolean checkIfPangram(String sentence) {
        HashSet<Character> h=new HashSet<>();
        char[] c=sentence.toCharArray();
        for(int i=0;i<c.length;i++){
            h.add(c[i]);
        }
        if(h.size()==26){
          return true;
        }
        return false;
    }
}