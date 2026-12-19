
class Solution {
    public long maximumSubarraySum(int[] nums, int k) {

        Map<Integer, Integer> map = new HashMap<>();

        long sum = 0;
        long max = 0;

        for (int i = 0; i < k; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
            sum += nums[i];
        }

        if (map.size() == k) {
            max = sum;
        }

        for (int i = k; i < nums.length; i++) {

            // Remove outgoing element
            int out = nums[i - k];

            map.put(out, map.get(out) - 1);

            if (map.get(out) == 0) {
                map.remove(out);
            }

            sum -= out;

            // Add incoming element
            int in = nums[i];

            map.put(in, map.getOrDefault(in, 0) + 1);

            sum += in;

            if (map.size() == k) {
                max = Math.max(max, sum);
            }
        }

        return max;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna