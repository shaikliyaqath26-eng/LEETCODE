int lengthOfLastWord(char* s) {
    int count=0;
    int n=strlen(s);
    for(int i=n-1;i>=0;i--){
        if(s[i]!=' '){
            count++;
        }
        else if(count>0){
            break;
        }
    }
    return count;
}