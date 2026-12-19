class MyQueue {
    Deque<Integer> st1;
    Deque<Integer> st2;

    public MyQueue() {
        st1 = new ArrayDeque<>();     
        st2 = new ArrayDeque<>();     
    }
    
    public void push(int x) {

        while(!st1.isEmpty()){
            st2.push(st1.pop());
        }
        st1.push(x);

        while(!st2.isEmpty()){
            st1.push(st2.pop());
        }
        
    }
    
    public int pop() {
        return st1.pop();
    }
    
    public int peek() {
        return st1.peek();
    }
    
    public boolean empty() {
        return st1.isEmpty();
    }
}

/**
 * Your MyQueue object will be instantiated and called as such:
 * MyQueue obj = new MyQueue();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.peek();
 * boolean param_4 = obj.empty();
 */

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna