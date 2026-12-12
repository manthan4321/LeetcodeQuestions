class Solution {
    public int[] canSeePersonsCount(int[] arr) {
        int []nge=new int[arr.length];
        Stack<Integer>st=new Stack<>();
        int n=arr.length;
        nge[n-1]=0;
        st.push(arr[n-1]);
        for(int i=n-2;i>=0;i--){
            int count=0;
            while(st.size()>0 && arr[i]>=st.peek()){
                st.pop();
                count++;
            }
            if(st.size()>0){
                count++;
            }
            nge[i]=count;
            st.push(arr[i]);
        }
        return nge;
        

        
    }
}