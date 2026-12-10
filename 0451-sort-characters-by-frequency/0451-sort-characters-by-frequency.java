import java.util.*;
class Solution {
    public String frequencySort(String s) {
        HashMap<Character,Integer> h=new HashMap<>();
        /*In HashMap directly from string to string we can't convert so we converted the string to array*/ 
        for(char n:s.toCharArray()){
            h.put(n,h.getOrDefault(n,0)+1);
        }
        StringBuilder result=new StringBuilder();
        while(!h.isEmpty()){
            char maxChar=' ';
            int max=0;
            for(char i:h.keySet()){
                if(h.get(i)>max){
                    max=h.get(i);
                    maxChar=i;
                }
            }
            for(int i=0;i<max;i++){
                result.append(maxChar);
            }
            h.remove(maxChar);
        }
        return result.toString();
    }
}