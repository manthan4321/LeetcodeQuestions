class MinStack {

    Stack<Integer>st=new Stack<>();
    Stack<Integer>st2=new Stack<>();

    public MinStack() {

        
    }
    
    public void push(int value) {
        st.push(value);
        if(st2.empty() || st2.peek()>value) st2.push(value);
        else st2.push(st2.peek());
        
    }
    
    public void pop() {
        st.pop();
        st2.pop();
        
    }
    
    public int top() {
        return st.peek();
        
    }
    
    public int getMin() {
        return st2.peek();
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */