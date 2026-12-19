class Solution {
    public int[] replaceElements(int[] nums) {
        int n=nums.length;
        Stack<Integer>st=new Stack<>();
        int i=n-2;
        int[]ans=new int[n];
        ans[n-1]=-1;
        st.push(nums[n-1]);
        while(i>=0){
            ans[i]=st.peek();
            if(nums[i]>st.peek()){
                st.push(nums[i]);
            }
            i--;
        }
        return ans;
    }
}