class Solution {
    public int subarraySum(int[] nums, int k) {
        int n=nums.length;
        int count=0;
        HashMap<Integer,Integer>map=new HashMap<>();
        map.put(0,1);
        int prefixsum=0;
        for(int i=0;i<n;i++){
            prefixsum+=nums[i];
            int target=prefixsum-k;
            if(map.containsKey(target)) {
                count+=map.get(target);
            }
            map.put(prefixsum,map.getOrDefault(prefixsum,0)+1);

        }
        return count;
        
    }
}