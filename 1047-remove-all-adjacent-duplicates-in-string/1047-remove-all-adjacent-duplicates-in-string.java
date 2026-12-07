class Solution {
    public String removeDuplicates(String s) {
        Stack<Character>st=new Stack<>();
        StringBuilder sb=new StringBuilder();
        int n=s.length();
        int i=0;
        while(i<n){
            if(st.empty() || st.peek()!=s.charAt(i)){
                st.push(s.charAt(i));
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