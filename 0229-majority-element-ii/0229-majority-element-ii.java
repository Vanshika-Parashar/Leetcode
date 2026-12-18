class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int n=nums.length;
        int freq1=0,ans1=0,freq2=0,ans2=0;
        for(int i=0;i<n;i++){
            if(nums[i]==ans1){
                freq1++;
            }else if(nums[i]==ans2){
                freq2++;
            }else if(freq1==0){
                freq1=1;
                ans1=nums[i];
            }else if(freq2==0){
                freq2=1;
                ans2=nums[i];
            }else{
                freq1--;
                freq2--;
            }
        }
        freq1=0;
        freq2=0;
        for(int i=0;i<n;i++){
            if(nums[i]==ans1){
                freq1++;
            }else if(nums[i]==ans2){
                freq2++;
            }
        }
        List<Integer>list=new ArrayList<>();
        if(freq1>n/3){
            list.add(ans1);
        }
        if(freq2>n/3){
            list.add(ans2);
        }
        return list;

    }
}