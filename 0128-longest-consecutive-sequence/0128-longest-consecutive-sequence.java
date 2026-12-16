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

// summary of this question-->
//step1)SBSE pehle sare elements set me add krdo because ye ques typical hashing ka ques hai
// step 2) set me add krne ke bad now moving to the main step
// step 3)ab hame ye check krna hai kya hmare element ka prevoius present hai in set because hame agr apni sequence start krwani hai to uska previous present nhi hona chahiye 
// step 4)after checking condition ki kya previous hai ya nhi agr previous nhi hota hai to iss case me ab sequence start kardo by assiggining count=1 and ek varible bnao jo hmare current element ko store kre (reason in next step)
// step5) now ab hame ye condition loop me lgani hai ki kya mere uss element ka ++ present hai matlab loop tab taak chelegi jab tak num+1 present hai or agr milavo element to count bhi bdhao and numm bhi ++ karo
// step 6 ab yahn num bdhane ka reason ye hai ki maanlo agr array hai 1 2 3 4 5 ab sequence 1 se start hoga to mera loop 2 ko check krega then count bhi bdhega num bhi fir num 3 ko check krega FIR 4 KO aise krke ye process chlta rhega 
// ab merko har element ka alg count nikaalna hai to count loop ke andar aayega and maxcount ko loop ke bhr update krta rhunga