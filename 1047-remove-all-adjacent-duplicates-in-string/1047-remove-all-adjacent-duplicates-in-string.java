class Solution {
    public String removeDuplicates(String s) {
        int n=s.length();
        Stack<Character>st=new Stack<>();
        StringBuilder sb=new StringBuilder();
        int i=0;
        while(i<n){
            char ch=s.charAt(i);
            if(st.empty() || st.peek()!=ch){
                st.push(ch);
                i++;
            }
            else{
                st.pop();
                i++;
            }
        }
        while(st.size()>0){
            sb.append(st.pop());
        }
        sb=sb.reverse();
        return sb.toString();


        
    }
}