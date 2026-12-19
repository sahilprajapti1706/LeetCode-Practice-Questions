class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {

        int n = nums.length;
        int[] ans = new int[n-k+1];

        Deque<Integer> q = new ArrayDeque<>();

        // First window
        for(int i = 0; i < k; i++) {

            while(!q.isEmpty() && nums[q.peekLast()] < nums[i]) {
                q.pollLast();
            }

            q.offerLast(i);
        }

        ans[0] = nums[q.peekFirst()];

        // Remaining windows
        for(int i = k; i < n; i++) {

            // Remove expired indices
            while(!q.isEmpty() && q.peekFirst() <= i-k) {
                q.pollFirst();
            }

            // Remove smaller elements
            while(!q.isEmpty() && nums[q.peekLast()] < nums[i]) {
                q.pollLast();
            }

            q.offerLast(i);

            ans[i-k+1] = nums[q.peekFirst()];
        }

        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna