bool checkDivisibility(int n) {
    int temp=n,sum=0,pdt=1,digit;
    while(temp!=0){
        digit=temp%10;
        sum=sum+digit;
        pdt=pdt*digit;
        temp=temp/10;
    }
    if(n%(sum+pdt)==0){
        return true;
    }
    return false;
}