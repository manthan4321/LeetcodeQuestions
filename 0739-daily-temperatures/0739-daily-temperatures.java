class Solution {
    public int[] dailyTemperatures(int[] t) {
        int []res=new int[t.length];
        int n=t.length;
        Stack<Integer>st=new Stack<>();
        res[n-1]=0;
        st.push(n-1);
        for(int i=n-2;i>=0;i--){
            while(st.size()>0 && t[i]>=t[st.peek()]) st.pop();
            if(st.size()==0) res[i]=0;
            else res[i]=st.peek()-i;
            st.push(i);
        }
        return res;
    }
}