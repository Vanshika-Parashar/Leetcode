class Solution {
    public int majorityElement(int[] nums) {
        int n=nums.length;
        int n2=n/2;
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int i=0;i<n;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        for(int i:map.keySet()){
            int freq=map.get(i);
            if(freq>n/2){
                return i;
            }
        }
        return 0;
        
    }
}