class Solution {
    public int[] sortByBits(int[] arr) {
        int count[]=new int[arr.length];

        for(int i=0;i<arr.length;i++){
            int num=arr[i];
            int c=0;
            while( num > 0){
                if((num & 1)==1) c++;

                num >>= 1;
            }

            count[i]=c;
        }
        
        for(int i=0;i<count.length-1;i++){
            int j=0;

            while(j < count.length-1-i){
                if( count[j] > count[j+1] || count[j]==count[j+1] && arr[j] > arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]= temp;

                    temp=count[j];
                    count[j]=count[j+1];
                    count[j+1]=temp;
                }

                j++;
            }
        }
        
        return arr;
    }
}