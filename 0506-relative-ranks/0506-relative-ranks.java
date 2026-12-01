class Solution {
    public String[] findRelativeRanks(int[] score) {
        int n=score.length;
        String[] s=new String[n];
        for(int i=0;i<n;i++){
            int rank=1;
            for(int j=0;j<n;j++){
                if(score[j]>score[i]){
                    rank++;
                }
            }
            if(rank==1){
                s[i]="Gold Medal";
            }
            else if(rank==2){
                s[i]="Silver Medal";
            }
            else if(rank==3){
                s[i]="Bronze Medal";
            }
            else{
                s[i]=String.valueOf(rank);
            }
        }
        return s;
    }
}