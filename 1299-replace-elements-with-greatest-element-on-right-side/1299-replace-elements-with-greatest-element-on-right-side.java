class Solution {
    public int[] replaceElements(int[] nums) {
        int n=nums.length;
        int max=nums[n-1];
        nums[n-1]=-1;
        int i=n-2;
        while(i>=0){
            int t=max;
            if(max<nums[i])max=nums[i];
            nums[i]=t;
            i--;
        }
        return nums;
    }
}