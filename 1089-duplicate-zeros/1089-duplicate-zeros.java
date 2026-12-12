class Solution {
    public void duplicateZeros(int[] arr) {
        int res[]=new int[arr.length];

        int k=0;
        for(int i=0;i<arr.length;i++){
            if(k==arr.length) break;

            if(arr[i]==0){
                res[k]=0;
                k++;

                if (k < arr.length) {
                    res[k] = 0;
                    k++;
                }
            }
            else{
                res[k]=arr[i];
                k++;
            }
        }

        for(int i=0;i<res.length;i++){
            arr[i]=res[i];
        }
    }
}