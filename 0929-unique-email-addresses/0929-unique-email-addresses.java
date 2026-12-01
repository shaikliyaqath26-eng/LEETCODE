import java.util.*;
class Solution {
    public int numUniqueEmails(String[] emails) {
        HashSet<String> s=new HashSet<>();
       for(int i=0;i<emails.length;i++){
         int search=emails[i].indexOf('@');
         StringBuilder sb=new StringBuilder();
         for(int j=0;j<search;j++){
            char ch=emails[i].charAt(j);
            if(ch=='.'){
                continue;
            }
            else if(ch=='+'){
                break;
            }
            else{
                sb.append(ch);
             }
          }
          String result=sb.toString()+emails[i].substring(search);
          s.add(result);
       }
       return s.size();
    }
}