class Solution {
    public String thousandSeparator(int n) {
        StringBuilder sb=new StringBuilder();
        if(n==0){
            return "0";
        }
        int count=0;
        while(n!=0){
            int rev=n%10;
            sb.append(rev);
            count++;
            n/=10;
            if(count==3&&n!=0){
                sb.append('.');
                count=0;
            }
        }
        return sb.reverse().toString();
    }
}