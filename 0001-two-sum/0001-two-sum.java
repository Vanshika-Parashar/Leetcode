class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n=nums.length;
        ArrayList<Integer>list=new ArrayList<>();
        for(int i:nums){
            list.add(i);

        }
        int[]ans=new int[2];
        for(int i=0;i<n;i++){
            int sub=target-nums[i];
            if(list.contains(sub)){
                int idx=list.indexOf(sub);
                if(i!=idx){
                    ans[0]=i;
                    ans[1]=idx;
                    break;
                }
            }
        }
        return ans;
    }
}