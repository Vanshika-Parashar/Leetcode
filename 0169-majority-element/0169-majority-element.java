class Solution {
    public int majorityElement(int[] nums) {
        int n=nums.length;
        int n2=n/2;
        Arrays.sort(nums);
        int freq=1;
        for(int i=1;i<n;i++){
            if(nums[i]==nums[i-1]){
                freq++;
            }else{
                if(freq>n/2)return nums[i-1];
                freq=1;
            }
        }
        return nums[n-1];
    }
}