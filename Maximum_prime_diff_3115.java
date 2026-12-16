class Maximum_prime_diff_3115 {
    static int prime(int num) {
        if (num <= 1) {
            return 0;
        }
        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0) {
                return 0;
            }
        }
        return 1;
    }

    static int maximumPrimeDifference(int[] nums) {
        int low = 0;
        int high = nums.length - 1;

        while (low <= high) {
            int first = prime(nums[low]);
            int second = prime(nums[high]);
            if (first == 1 && second == 1) {

                return high - low;
            } else if (first == 1) {

                high--;

            } else if (second == 1) {

                low++;

            } else {
                low++;
                high--;
            }

        }
        return 0;
    }
    public static void main(String[] args) {
        // Test case 1
        int[] nums = {4,2,9,5,3};
        System.out.println(maximumPrimeDifference(nums));

        // Test case 2
        int[] nums2 = {4,8,2,8};
        System.out.println(maximumPrimeDifference(nums2));
    }
}


//Solved Date:16/12/2026
//problem link:https://leetcode.com/problems/maximum-prime-difference/description/






//This problem is solved by using two pointers approach && prime checking. We start with two pointers, 
// one at the beginning of the array and the other at the end. We check if both numbers at these pointers are prime. 
// If they are, we return the difference between their indices. 
// If only one of them is prime, we move the pointer that points to the non-prime number inward. 
// If neither is prime, we move both pointers inward. We continue this process until the two pointers meet or cross each other. 
// If no prime numbers are found, we return 0.