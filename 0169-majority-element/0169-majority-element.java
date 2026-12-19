class Solution {
    public int majorityElement(int[] nums) {
        int n=nums.length;
        int freq=0;
        int ans=0;
        for(int i=0;i<n;i++){
            if(ans==nums[i]){
                freq++;
            }else if(freq==0){
                freq=1;
                ans=nums[i];
            }else{
                freq--;
            }
        }
        return ans;
    }
}