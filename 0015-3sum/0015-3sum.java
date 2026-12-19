class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        int st=0;
        int end=0;
        int n=nums.length;
        List<List<Integer>>ansList=new ArrayList<>();
        for(int i=0;i<n;i++){
            if(i>0 && nums[i]==nums[i-1])continue;
            if(nums[i]>0)break;
            st=i+1;
            end=n-1;
            while(st<end){
                int sum=nums[i]+nums[st]+nums[end];
                if(sum==0){
                    List<Integer>ans=new ArrayList<>();
                    ans.add(nums[i]);
                    ans.add(nums[st]);
                    ans.add(nums[end]);
                    ansList.add(ans);
                    st++;
                    end--;
                    while(st<end && nums[st]==nums[st-1])st++;
                    while(st<end && nums[end]==nums[end+1])end--;
                }
                else if(sum<0){
                    st++;
                }
                else{
                    end--;
                }
                
            }
        }
        return ansList;
    }
}