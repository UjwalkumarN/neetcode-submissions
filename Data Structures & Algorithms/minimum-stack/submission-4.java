class MinStack {
    Stack<Long> s;
    long minVal;

    public MinStack() {
        s = new Stack<>();
    }
    
    public void push(long val) {
        
        if(s.isEmpty()){
            s.push(val);
            minVal = val;
        }
        else{
            if(val < minVal){
                s.push(2 * val - minVal);
                minVal = val;
            }else{
                s.push(val);
            }
        }
    }
    
    public void pop() {
        if(s.peek()< minVal){
            minVal = 2 * minVal - s.peek();
        }
        s.pop();
       
    }
    
    public long top() {
        if (s.peek() < minVal) {
        return minVal; 
    }
    return s.peek();
    }
    
    public long getMin() {
        return minVal;
    }
}
