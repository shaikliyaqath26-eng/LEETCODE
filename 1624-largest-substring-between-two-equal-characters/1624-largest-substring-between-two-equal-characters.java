class Solution {
    public int maxLengthBetweenEqualCharacters(String s) {
        int max=-1;
        for(int i=0;i<s.length();i++){
            for(int j=i+1;j<s.length();j++){
                if(s.charAt(i)==s.charAt(j)){
                    int count=j-i-1; //for second example j=3,i=0,j-i-1 we do 
                    max=Math.max(max,count);
                }
            }
        }   
        return max;
    }
}