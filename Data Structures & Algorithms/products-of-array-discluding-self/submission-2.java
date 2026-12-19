class Solution {
    public int[] productExceptSelf(int[] nums) {

        int n = nums.length;
        int[] result = new int[n];

        // Calculate prefix product
        int pre = 1;

        for(int i = 0; i < n; i++) {

            result[i] = pre;

            pre = pre * nums[i];
        }

        // Calculate suffix product
        int post = 1;

        for(int i = n - 1; i >= 0; i--) {

            result[i] = result[i] * post;

            post = post * nums[i];
        }

        return result;
    }
}