bool isPowerOfThree(int n) {
    int temp=n;
    int count=0;
    int power=1;
    if(n<=0){
        return false;
    }
    while(n>1){
      if(n%3==0){
        count++;
        n/=3;
      }
      else{
        return false;
      }
    }
    power=pow(3,count);
    if(power==temp){
        return true;
    }
    return false;
} 
