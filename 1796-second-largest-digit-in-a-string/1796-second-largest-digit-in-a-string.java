class Solution {
    public int secondHighest(String s) {
     //   StringBuilder sb=new StringBuilder(); using string builder
       int max=-1;
       int secMax=-1;
        for(int i=0;i<s.length();i++){
            if(Character.isDigit(s.charAt(i))){
          //      sb.append(s.charAt(i))
            int digit=s.charAt(i)-'0';/*here we subtract with '0' so that we get the value in integer*/
            if(digit>max){
                secMax=max;
                max=digit;
            }
            else if(digit<max&&digit>secMax){
                secMax=digit;
            }
        }
        }
        return secMax;
    }
}