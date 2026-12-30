class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String , Integer> map=new HashMap<>();

        for(int i=0;i<arr.length;i++){
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }

        int j=0;
        while(k != 0 && j < arr.length){
            if(map.get(arr[j]) == 1 ){
                k--;

                if(k==0) return arr[j];
            }

            j++;
        }

        return "";
    }
}