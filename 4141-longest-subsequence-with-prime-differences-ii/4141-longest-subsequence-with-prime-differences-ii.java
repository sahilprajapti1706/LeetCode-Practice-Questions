
class Solution {
    public int longestGoodSubsequence(int[] nums) {
        int n = nums.length;
        int maxDiff = 0;

        for (int num : nums) {
            maxDiff = Math.max(maxDiff, num);
        }

        // Precompute prime numbers
        boolean[] prime = new boolean[maxDiff + 1];
        Arrays.fill(prime, true);

        prime[0] = false;
        prime[1] = false;

        for (int i = 2; i * i <= maxDiff; i++) {
            if (prime[i]) {
                for (int j = i * i; j <= maxDiff; j += i) {
                    prime[j] = false;
                }
            }
        }

        // Dynamic Programming
        int[] dp = new int[n];
        Arrays.fill(dp, 1);

        int ans = 1;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                int diff = Math.abs(nums[i] - nums[j]);

                if (prime[diff]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }

            ans = Math.max(ans, dp[i]);
        }

        return ans;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna