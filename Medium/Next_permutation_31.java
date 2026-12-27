class Next_permutation_31 {
    public static void sort(int[] nums, int low, int high) {
      while(low<=high){
        int temp=nums[low];
        nums[low]=nums[high];
        nums[high]=temp;
        low++;
        high--;
      }
    }

    public  static void nextPermutation(int[] nums) {
        int digit_swap = -1;
        for (int i = nums.length - 1; i > 0; i--) {

            if (nums[i] > nums[i - 1]) {
                digit_swap = i - 1;
                break;
            }

        }

        if (digit_swap == -1)

        {
            sort(nums, 0, nums.length - 1);
            return;
        }
        int min = Integer.MAX_VALUE;
        int p = -1;
        for (int i = nums.length - 1; i > digit_swap; i--) {
            if (digit_swap == -1) {
                sort(nums, 0, nums.length - 1);
                break;
            } else if (nums[i] < min && nums[digit_swap] < nums[i]) {
                min = nums[i];
                p = i;
            }
        }
        int temp = nums[digit_swap];
        nums[digit_swap] = min;
        if (p != -1) {
            nums[p] = temp;
        }
        //nums[p] = temp;

        sort(nums, digit_swap + 1, nums.length - 1);

    }
    public static void main(String[] args) {

        //Test case 1
        int[] nums = {1, 2, 3};
        nextPermutation(nums);
        for (int num : nums) {
            System.out.print(num + " ");
        }
        System.out.println();

        //Test case 2
        int[] nums2 = {3, 2, 1};
        nextPermutation(nums2);
        for (int num : nums2) {
            System.out.print(num + " ");
        }
        System.out.println();


        //Test case 3
        int[] nums3 = {1, 1, 5};
        nextPermutation(nums3);
        for (int num : nums3) {
            System.out.print(num + " ");
        }   
    }
}


//Solved date:26/12/2026
//This code finds the next lexicographical permutation of a given integer array.
// If such a permutation is not possible (i.e., the array is sorted in descending order), it rearranges the array to the lowest possible order (sorted in ascending order).

//Problem link:https://leetcode.com/problems/next-permutation/?envType=study-plan-v2&envId=leetcode-75

