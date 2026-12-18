class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int n=nums.length;
        int n2=n/3;
        List<Integer>list=new ArrayList<>();
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int i:nums){
            map.put(i,map.getOrDefault(i,0)+1);
        }
        for(int i:map.keySet()){
            int freq=map.get(i);
            if(freq>n2){
                list.add(i);
            }
        }
        return list;
    }
}