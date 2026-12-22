import java.util.*;
class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> h=new HashMap<>();
        char[] c=s.toCharArray();
        for(char n:c){
            h.put(n,h.getOrDefault(n,0)+1);
        }
        int result=0;
        while(h.size()>k){
           int min=Integer.MAX_VALUE;
           char ch=' ';
           for(char key:h.keySet()){
              if(h.get(key)<min){
                 min=h.get(key);
                 ch=key;
              }
           }
            result+=min;
            h.remove(ch);
        }
         return result;
    }
}