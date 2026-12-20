
class Solution {
    public long countPairs(int[] nums, int d) {
        HashMap<Integer, Integer> map = new HashMap<>();

        long ans = 0;

        for (int j = d; j < nums.length; j++) {

            // Add the newly eligible index
            int digitSum = getDigitSum(nums[j - d]);
            map.put(digitSum, map.getOrDefault(digitSum, 0) + 1);

            // Count previous indices with same digit sum
            int currSum = getDigitSum(nums[j]);
            ans += map.getOrDefault(currSum, 0);
        }

        return ans;
    }

    private int getDigitSum(int num) {
        int sum = 0;

        while (num > 0) {
            sum += num % 10;
            num /= 10;
        }

        return sum;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna