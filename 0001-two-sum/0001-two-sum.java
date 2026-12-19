class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n=nums.length;
        int[]ans=new int[2];
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int i=0;i<n;i++){
            int sub=target-nums[i];
            if(map.containsKey(sub)){
                ans[0]=i;
                ans[1]=map.get(sub);
                break;
            }else{
                map.put(nums[i],i);
            }
        }
        return ans;
    }
}