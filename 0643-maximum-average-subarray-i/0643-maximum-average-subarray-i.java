class Solution {
    public double findMaxAverage(int[] nums, int k) {

        double sum = 0;

        // Calculate sum of first window
        for(int i = 0; i < k; i++) {
            sum += nums[i];
        }

        double maxAvg = sum / k;

        // Slide the window
        for(int i = k; i < nums.length; i++) {

            // Remove outgoing element and add incoming element
            sum += nums[i] - nums[i-k];

            // Update maximum average
            maxAvg = Math.max(maxAvg, sum / k);
        }

        return maxAvg;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna