class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character>set=new HashSet<>();
        if(s.length()==0) return 0;
        int i=0,j=0,len=0,maxlen=Integer.MIN_VALUE;
        while(j<s.length()){
            char ch=s.charAt(j);
            if(!set.contains(ch)){
                set.add(ch);
                j++;
            }
            else{
                len=j-i;
                maxlen=Math.max(len,maxlen);
                while(s.charAt(i)!=s.charAt(j)){
                    char chr=s.charAt(i);
                    set.remove(chr);
                    i++;
                }
                i++;
                j++;
                
            }
            
        }
        len=j-i;
        maxlen=Math.max(len,maxlen);
        return maxlen;

       
        
    }
}