import java.util.*;
class Solution {
    public int uniqueMorseRepresentations(String[] words) {
        String[] morse={".-","-...","-.-.","-..",".","..-.","--.","....","..",".---","-.-",".-..","--","-.","---",".--.","--.-",".-.","...","-","..-","...-",".--","-..-","-.--","--.."};
        HashSet<String> set=new HashSet<>();
        for(int i=0;i<words.length;i++){
            String s="";
            for(int j=0;j<words[i].length();j++){
               int index=words[i].charAt(j)-'a';
               s+=morse[index];
            }
            set.add(s);
        }
        return set.size();
    }
}