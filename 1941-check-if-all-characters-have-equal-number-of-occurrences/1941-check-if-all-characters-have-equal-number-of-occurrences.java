import java.util.*;
class Solution {
    public boolean areOccurrencesEqual(String s) {
        HashMap<Character,Integer> h=new HashMap<>();
        for(char n:s.toCharArray()){
            h.put(n,h.getOrDefault(n,0)+1);
        }
        int check=h.get(s.charAt(0));
        for(char i:h.keySet()){
            if(h.get(i)!=check){
                return false;
            }
        }
        return true;
    }
}