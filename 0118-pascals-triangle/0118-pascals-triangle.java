class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> ans=new ArrayList<>();

        for(int i=0;i<numRows;i++){
            List<Integer> row=new ArrayList<>();
            for(int j=0;j<=i;j++){
                if(i==j || j==0){
                    row.add(1);
                }else{
                    int n=ans.get(i-1).get(j-1)+ans.get(i-1).get(j);
                    row.add(n);
                }
            }

            ans.add(row);
        }

        return ans;
    }
}