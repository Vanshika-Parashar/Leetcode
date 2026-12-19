class Solution {
    public List<List<Integer>> generate(int numRows) {
        ArrayList<List<Integer>>list=new ArrayList<>();
        for(int i=0;i<numRows;i++){
            List<Integer>row=new ArrayList<>();
            for(int j=0;j<=i;j++){
                if(j==0 || j==i){
                    row.add(1);
                }else{
                    List<Integer>prev=list.get(list.size()-1);
                    row.add(prev.get(j)+prev.get(j-1));
                }
            }
            list.add(row);
        }
        
        return list;
    }
}