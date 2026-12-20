
class Solution {
    public int[] balancedSplits(String s, String[] queries) {
        int n = s.length();

        int[][] prefix = new int[n][26];
        int[][] suffix = new int[n][26];

        // Build prefix frequency
        for (int i = 0; i < n; i++) {
            if (i > 0) {
                prefix[i] = prefix[i - 1].clone();
            }
            prefix[i][s.charAt(i) - 'a']++;
        }

        // Build suffix frequency
        for (int i = n - 1; i >= 0; i--) {
            if (i < n - 1) {
                suffix[i] = suffix[i + 1].clone();
            }
            suffix[i][s.charAt(i) - 'a']++;
        }

        // Precompute answers for all ranges
        int[][] answer = new int[26][26];

        for (int c = 0; c < 26; c++) {
            for (int d = c; d < 26; d++) {

                answer[c][d] = -1;

                for (int i = 0; i < n - 1; i++) {
                    int left = 0;
                    int right = 0;

                    for (int ch = c; ch <= d; ch++) {
                        if (prefix[i][ch] > 0) left++;
                        if (suffix[i + 1][ch] > 0) right++;
                    }

                    if (left == right) {
                        answer[c][d] = i;
                        break;
                    }
                }
            }
        }

        // Answer queries
        int[] result = new int[queries.length];

        for (int i = 0; i < queries.length; i++) {
            int c = queries[i].charAt(0) - 'a';
            int d = queries[i].charAt(1) - 'a';

            result[i] = answer[c][d];
        }

        return result;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna