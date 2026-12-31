import java.util.*;
class Solution {
    public String kthDistinct(String[] arr, int k) {
        LinkedHashMap<String,Integer> h=new LinkedHashMap<>();
        for(String n:arr){
            h.put(n,h.getOrDefault(n,0)+1);
        }
        int count=0;
        for(String i:h.keySet()){
            if(h.get(i)==1){
                count++;
                if(count==k){
                    return i;
                }
            }
        }
        return "";
    }
}