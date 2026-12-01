char* removeOuterParentheses(char* s) {
    int l=strlen(s);
    int count=0;
    int j=0;
    char *result=malloc(l+1);
    for(int i=0;i<l;i++){
       if(s[i]=='('){
         if(count>0){
            result[j++]=s[i];
         }
         count++;
       }
       else{
          count--;
          if(count>0){
            result[j++]=s[i];
          }
       }
    }
    result[j]='\0';
    return result;
}