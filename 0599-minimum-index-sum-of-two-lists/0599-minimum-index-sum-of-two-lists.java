class Solution {
    public String[] findRestaurant(String[] list1, String[] list2) {
        String[] s=new String[1000];
        int count=0;
        int min=Integer.MAX_VALUE;
        for(int i=0;i<list1.length;i++){
            for(int j=0;j<list2.length;j++){
                if(list1[i].equals(list2[j])){
                    int sum = i+j;
                    if(sum<min){
                        min=sum;
                        count=0;
                        s[count]=list1[i];
                        count++;
                    }
                    else if(sum==min){
                        s[count]=list1[i];
                        count++;
                    }
                }
            }
        }
        String[] result=new String[count];
        for(int i=0;i<count;i++){
            result[i]=s[i];
        }
        return result;
    }
}
