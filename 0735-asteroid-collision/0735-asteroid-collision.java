
class Solution {

    public int[] asteroidCollision(int[] a) {
        int n=a.length;
        Stack<Integer>st=new Stack<>();
        Stack<Integer>st2=new Stack<>();

        for(int i=0;i<n;i++){
            if(st.empty() || (st.peek()>0 && a[i]>0) || (st.peek()<0 && a[i]<0) || (st.peek()<0 && a[i]>0))
                st.push(a[i]);

            else if(a[i]<0){
                while(st.size()>0 && st.peek()>0 && (a[i]+st.peek())<0){
                    st.pop();
                }

                if(st.size()>0 && a[i]+st.peek()==0){
                    st.pop();
                }
                else if(st.size()==0 || st.peek()<0){
                    st.push(a[i]);
                }
            }
        }

        int[]arr=new int[st.size()];
        int index=0;

        while(st.size()>0){
            st2.push(st.pop());
        }

        while(st2.size()>0){
            arr[index]=st2.pop();
            index++;
        }

        return arr;
    }
}
