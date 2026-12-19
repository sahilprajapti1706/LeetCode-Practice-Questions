class Solution {
    public int numOfSubarrays(int[] arr, int k, int t) {
        double sum =0;
        double avg;
        int ans=0;

        for(int i=0;i<k;i++){
            sum += arr[i];
        }

        if(sum/k >= t){
            ans++;
        }

        for(int i=k;i<arr.length;i++){

            sum -= arr[i-k];
            sum += arr[i];

            if(sum/k >= t){
                ans++;
            }
        }

        return ans;

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna