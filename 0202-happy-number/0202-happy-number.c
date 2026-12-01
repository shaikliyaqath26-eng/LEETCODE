bool isHappy(int n) {
    while(n!=1&&n!=4){
        int sum=0;
        while(n>0){
            int rev=n%10;
            int check=rev*rev;
            sum+=check;
            n=n/10;
        }
        n=sum;
    }
    if(n==1){
        return true;
    }
    return false;
}