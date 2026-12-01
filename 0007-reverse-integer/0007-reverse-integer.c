int reverse(int x){
    int n=x;
    int sum=0;
    while(n!=0){
        int rev=n%10;
        n=n/10;
        if(sum>INT_MAX/10||(sum==INT_MAX/10&&rev>7)){
            return 0;
        }
        if(sum<INT_MIN/10||(sum==INT_MIN/10&&rev<-8)){
            return 0;
        }
        sum=sum*10+rev;;
    }
    return sum;
}