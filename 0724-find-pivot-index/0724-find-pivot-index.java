
class Solution {
    public int pivotIndex(int[] nums) {

        int total = 0;

        // Step 1: Calculate total sum
        for (int i = 0; i < nums.length; i++) {
            total = total + nums[i];
        }

        // Step 2: Calculate left sum
        int leftSum = 0;

        for (int i = 0; i < nums.length; i++) {

            // Step 3: Calculate right sum
            int rightSum = total - leftSum - nums[i];

            // Step 4: Check pivot condition
            if (leftSum == rightSum) {
                return i;
            }

            // Step 5: Update left sum
            leftSum = leftSum + nums[i];
        }

        return -1;
    }
}
