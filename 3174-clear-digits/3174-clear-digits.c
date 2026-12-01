char* clearDigits(char* s) {
    int j=0;
    for(int i=0;s[i]!='\0';i++){
        if(s[i]>='0'&&s[i]<='9'){
            j--;
        }
        else{
            s[j]=s[i];
            j++;
        }
    }
    s[j]='\0';
    return s;
}