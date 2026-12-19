class Solution {
    public int[] rearrangeArray(int[] nums) {
        int n=nums.length;
        int[]pos=new int[n/2];
        int[]neg=new int[n/2];
        int k=0;
        for(int i=0;i<n;i++){
            if(nums[i]>0){
                pos[k]=nums[i];
                k++;
            }
        }
        k=0;
        for(int i=0;i<n;i++){
            if(nums[i]<0){
                neg[k]=nums[i];
                k++;
            }
        }
        k=0;
        for(int i=0;i<pos.length;i++){
            nums[k]=pos[i];
            k+=2;
        }
        k=1;
        for(int i=0;i<pos.length;i++){
            nums[k]=neg[i];
            k+=2;
        }
        return nums;
    }
}