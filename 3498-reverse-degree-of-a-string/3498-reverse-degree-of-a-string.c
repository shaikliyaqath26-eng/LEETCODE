int reverseDegree(char* s) {
    int sum=0;
    int pdt=1;
    int ind=1;
    for(int i=0;s[i]!='\0';i++){
       ind=i+1;
       pdt=27-(s[i]-'a'+1);
       sum+=ind*pdt;
    }
    return sum;
}