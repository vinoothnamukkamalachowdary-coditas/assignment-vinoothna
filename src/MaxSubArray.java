class MaxSubArray {
    public static void main(String[] args) {

        int[] nums = {-2, 1, -3, 4, -1, 2, 1};
        int maxSum = nums[0];

        // starting index
        for (int i = 0; i < nums.length; i++) {
            int currentSum = 0;

            // ending index
            for (int j = i; j < nums.length; j++) {
                currentSum = currentSum + nums[j];

                if (currentSum > maxSum) {
                    maxSum = currentSum;
                }
            }
        }

        System.out.println("Maximum Subarray Sum = " + maxSum);
    }
}