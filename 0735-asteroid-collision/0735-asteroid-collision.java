class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Deque<Integer> st = new ArrayDeque<>();

        for(int ast: asteroids){
            if(ast>=0){
                st.push(ast);
            }else{
                if(st.isEmpty()){
                    st.push(ast);
                }else if(!st.isEmpty() && st.peek()<0){
                     st.push(ast);
                }else{
                    boolean destory = false;
                    while(!st.isEmpty() && ast<0 && st.peek() > 0 ){
                        if(Math.abs(ast) > Math.abs(st.peek())){
                            st.pop();
                            continue;
                        }
                        else if(Math.abs(ast) < Math.abs(st.peek())){
                            destory = true;
                            break;
                        }else{
                            st.pop();
                            destory = true;
                            break;
                        }

                    }
                    if(destory == false){
                        st.push(ast);
                    }
                }
            }
        }

        int[] ans = new int[st.size()];
        for(int i = st.size()-1;i>=0;i--){
            ans[i] = st.pop();
        }

        return ans;

        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna