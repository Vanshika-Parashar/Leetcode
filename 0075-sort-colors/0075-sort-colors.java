class Solution {
    public void sortColors(int[] nums) {
        int low=0,mid=0,high=nums.length;
        while(mid<=high-1){
            if(nums[mid]==0){
                int temp=nums[mid];
                nums[mid]=nums[low];
                nums[low]=temp;
                low++;
                mid++;
        
            }
            else if(nums[mid]==1){
                mid++;
            }
            else{
                int temp=nums[mid];
                nums[mid]=nums[high-1];
                nums[high-1]=temp;
             
                high--;
            }
        }
    }
}