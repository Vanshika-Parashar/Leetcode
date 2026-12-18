class Solution {
    public void nextPermutation(int[] nums) {
        //find pivot
        int pivot=-1;
        int n=nums.length;
        for(int i=n-2;i>=0;i--){
            if(nums[i]<nums[i+1]){
                pivot=i;
                break;
            }
        }
        //find smallest element greater than nums[pivot] 
        //so rightmost element greater than nums[pivot] and then swap
        if(pivot!=-1){
            for(int i=n-1;i>pivot;i--){
                if(nums[i]>nums[pivot]){
                    int temp=nums[pivot];
                    nums[pivot]=nums[i];
                    nums[i]=temp;
                    break;
                }
            }
        }
    
        //reverse lements from pivot+1 to end
        int st=pivot+1;
        int end=n-1;
        while(st<=end){
            int temp=nums[st];
            nums[st]=nums[end];
            nums[end]=temp;
            st++;
            end--;
        }
        
    }
}