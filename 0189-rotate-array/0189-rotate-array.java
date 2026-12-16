class Solution {
    public void rotate(int[] nums, int k) {
        int n=nums.length;
        k=k%n;
        change(nums,n-k,n-1);
        change(nums,0,n-k-1);
        change(nums,0,n-1);
        
    }
    public void change(int[]nums,int st,int end){
        while(st<=end){
            int temp=nums[st];
            nums[st]=nums[end];
            nums[end]=temp;
            st++;
            end--;
        }

    }
}