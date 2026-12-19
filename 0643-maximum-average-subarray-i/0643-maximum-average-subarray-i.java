class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double maxAvg = Integer.MIN_VALUE;
        double sum=0;

        for(int i=0;i<k;i++){
            sum += nums[i];
        }
        maxAvg = sum/k;

        for(int i=k, j=0;i<nums.length;i++,j++){
            sum -= nums[j];

            sum += nums[i];

            maxAvg = Math.max(maxAvg, sum/k);
        }

        return maxAvg;


    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna