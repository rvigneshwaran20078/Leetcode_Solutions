import java.util.ArrayList;
import java.util.List;
class Lonely_number_2150 {
    public static List<Integer> findLonely(int[] nums) {
        int max = nums[0];
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > max) {
                max = nums[i];
            }
        }
        int[] frequency = new int[max + 2];// Why max + 2? Because we need to check for num+1 and num-1, so we need to make sure that the frequency array has enough space to accommodate those indices.
        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];
            frequency[num]++;
        }
        ArrayList<Integer> ans = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            int num=nums[i];
            if ((i != 0 || i != nums.length - 1) && num!=0){
                if (frequency[num] == 1 && frequency[num - 1] == 0 && frequency[num + 1] == 0) {
                    ans.add(num);
                }
            }
            else if(i==0 || num==0){
                if (frequency[num] == 1 && frequency[num + 1] == 0) {
                    ans.add(num);
                }

            }
            else{
                if (frequency[num] == 1 && frequency[num-1] == 0) {
                    ans.add(num);
                }

            }

        }
        return ans;

    }
    public static void main(String[] args) {
        // Test case 1
        int[] nums1 = {10, 6, 5, 8};
        System.out.println(findLonely(nums1)); // Output: [10, 8]

        // Test case 2
        int[] nums2 = {1, 3, 5, 3};
        System.out.println(findLonely(nums2)); // Output: [1, 5]

        // Test case 3
        int[] nums3 = {7, 3, 9, 5, 6};
        System.out.println(findLonely(nums3)); // Output: [7, 9]

        // Test case 4
        int[] nums4={61,83,92,92,42,60,16,45,32,14,40,7,10,34,62,33,65,79,7,14,85,21,36,5,99,25,0,14,52,41,40};
        System.out.println(findLonely(nums4)); // Output: [61, 83, 92, 42, 60, 16, 45, 32, 14, 40, 7, 10, 34, 62, 33, 65, 79, 7, 14, 85, 21, 36, 5, 99, 25, 0, 14, 52, 41, 40]

    }
}

//Solved date:25/12/2026
//Problem link:https://leetcode.com/problems/find-all-lonely-numbers-in-the-array/?envType=problem-list-v2&envId=counting
//This problem can be solved using a frequency array to count the occurrences of each number in the input array.