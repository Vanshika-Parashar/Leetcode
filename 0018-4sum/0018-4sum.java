class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        Arrays.sort(nums);
        List<List<Integer>>ansList=new ArrayList<>();
        int st=0;
        int end=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            if(i>0 && nums[i]==nums[i-1])continue;
            for(int j=i+1;j<n;){
                
                st=j+1;
                end=n-1;
                while(st<end){
                    long  sum=(long)nums[i]+(long)nums[j]+(long)nums[st]+(long)nums[end];
                    if(sum<target){
                        st++;
                    }
                    else if(sum>target){
                        end--;
                    }
                    else{
                        List<Integer>ans=new ArrayList<>();
                        ans.add(nums[i]);
                        ans.add(nums[j]);
                        ans.add(nums[st]);
                        ans.add(nums[end]);
                        ansList.add(ans);
                        st++;
                        end--;
                        while(st<end && nums[st]==nums[st-1])st++;
                        while(st<end && nums[end]==nums[end+1])end--;
                    }
                }
                j++;
                while(j<n && nums[j]==nums[j-1])j++;
            }
        }
        return ansList;
    }
}