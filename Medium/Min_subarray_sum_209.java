class Min_subarray_sum_209{
    public static int minSubArrayLen(int target, int[] nums) {
        int n=nums.length;
        int left=0;
        
        int sum=0;
        int min=Integer.MAX_VALUE;
        
        for(int right=0;right<n;right++){
            sum+=nums[right];
            while(sum>=target){
                int dis=right-left+1;
                if(dis<min){
                    min=dis;
                }
                sum-=nums[left];
                left++;
            }
        }
        if(min==Integer.MAX_VALUE){
            return 0;
        }
        return min;
    }
    public static void main(String[] args){
        //Testcase 1
        int[] num1={2,3,1,2,4,3};
        int target1=7;
        System.out.println(minSubArrayLen(target1,num1));
        //Testcase 2
        int[] num2={1,4,4};
        int target2=1;
        System.out.println(minSubArrayLen(target2,num2));


    }
}


//Solved date:27/12/2026

//This problem is solved using sliding window technique. The idea is to maintain a window of elements that have a sum greater than or equal to the target.
//  We keep expanding the window by moving the right pointer and when the sum becomes greater than or equal to the target, we try to shrink the window from the left side to find the minimum length of subarray that satisfies the condition.

//Problem link: https://leetcode.com/problems/minimum-size-subarray-sum/description/
