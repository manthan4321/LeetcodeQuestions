class Solution {
    public int calPoints(String[] arr) {
        Stack<Integer>st=new Stack<>();
        int n=arr.length;
        for(int i=0;i<n;i++){
            String s=arr[i];
            if(s.equals("C")){
                st.pop();
            }
            else if(s.equals("D")){
                st.push(2*st.peek());

            }
            else if(s.equals("+")){
                int first=st.pop();
                int second=st.pop();
                int sum=first+second;
                st.push(second);
                st.push(first);
                st.push(sum);

            }
            else{
                st.push(Integer.parseInt(arr[i]));
            }
        }
        int result=0;
        while(st.size()>0){
            result+=st.pop();

        }
        return result;
        
        
    }
}