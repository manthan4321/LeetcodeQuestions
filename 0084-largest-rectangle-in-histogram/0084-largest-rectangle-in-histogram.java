class Solution {
    public int largestRectangleArea(int[] heights) {
        int n=heights.length;
        int []ans=new int[n];
        int []nse=new int[n];
        Stack<Integer>st=new Stack<>();
        int []pse=new int[n];
        Stack<Integer>st2=new Stack<>();
        nse[n-1]=n;
        st.push(n-1);
        for(int i=n-2;i>=0;i--){
            while(st.size()>0 && heights[i]<=heights[st.peek()]) st.pop();
            if(st.size()==0) nse[i]=n;
            else nse[i]=st.peek();
            st.push(i);
        }
        pse[0]=-1;
        st2.push(0);
        for(int i=1;i<n;i++){
            while(st2.size()>0 && heights[i]<=heights[st2.peek()]) st2.pop();
            if(st2.size()==0) pse[i]=-1;
            else pse[i]=st2.peek();
            st2.push(i);
        }

        for(int i=0;i<n;i++){
            ans[i]=heights[i]*(nse[i]-pse[i]-1);
        }
        int max=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            max=Math.max(ans[i],max);
        }
        return max;

        
    }
}