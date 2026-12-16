class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length==0) return 0;
        int n=nums.length;
        HashSet<Integer>set=new HashSet<>();
        for(int i=0;i<n;i++){
            set.add(nums[i]);
        }
        int maxcount=Integer.MIN_VALUE;
        for(int ele : set){
            int count=0;
            if(!set.contains(ele-1)){
                // sequence start hogya hai 
                count=1;
                int x=ele;
                while(set.contains(x+1)){
                    count++;
                    x++;
                }
                maxcount=Math.max(count,maxcount);
                
            }
        }
        return maxcount;

        

        
    }
}