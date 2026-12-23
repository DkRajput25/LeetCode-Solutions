class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int start = 0;
        int sum = 0;
        int end = 0;
        int count = 0;
        while (end < arr.length) {
            sum += arr[end];
            int n = end - start + 1;
            if (n == k) {
                int avg = sum / k;
                if (avg >= threshold) {
                    count++;
                }
                sum -= arr[start];
                start++;

            }
            end++;

        }
        return count;

    }
}