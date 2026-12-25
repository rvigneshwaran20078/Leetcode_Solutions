public class Maximum_subarray_53 {
    public static int maxSubArray(int[] nums) {
        int max_sum = nums[0];
        int current_sum = nums[0];

        for (int i = 1; i < nums.length; i++) {
                current_sum = (nums[i] > current_sum + nums[i]) ? nums[i] : current_sum + nums[i];
                max_sum = (current_sum > max_sum) ? current_sum : max_sum;
        }

        return max_sum;
    }
    public static void main(String[] args) {
        // Test case 1
        int[] nums1 = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        System.out.println(maxSubArray(nums1)); // Output: 6

        // Test case 2
        int[] nums2 = {1};
        System.out.println(maxSubArray(nums2)); // Output: 1

        // Test case 3
        int[] nums3 = {5, 4, -1, 7, 8};
        System.out.println(maxSubArray(nums3)); // Output: 23
    }
}


//Solved date:25/12/2026
//Problem link:https://leetcode.com/problems/maximum-subarray/description/?envType=problem-list-v2&envId=array
//This problem can be solved using Kadane's algorithm which is a dynamic programming approach. 
// The idea is to iterate through the array while keeping track of the maximum sum of the subarray ending at the current position and updating the overall maximum sum found so far.

