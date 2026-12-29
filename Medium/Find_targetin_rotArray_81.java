class Find_targetin_rotArray_81{
    private static boolean find(int nums[],int target){
        int low=0;
        int high=nums.length-1;
        int mid=0;
        while(low<=high){
            mid=(low+(high-low))/2; //To prevent overflow
            if(nums[mid]==target){
                return true;
            }


            //validation if nums[low]==nums[mid]==nums[high]
            if(nums[low]==nums[mid] && nums[mid]==nums[high]){
                low++;
                high--;
                continue;
            }
            //Find Left part is sorted
            if(nums[low]<=nums[mid]){
                if(nums[low]<=target && target<nums[mid]){
                    high=mid-1;
                }
                else{
                    low=mid+1;
                }
            }
            //Find Right part is sorted
            else{
                if(nums[mid]<target && target<=nums[high]){
                    low=mid+1;
                }
                else{
                    high=mid-1;
                }
            }

        }
        return false;
    }
    public static void main(String[] args){

        //Test case1

        int[] nums1={2,5,6,0,0,1,2};
        int target1=0;
        System.out.println(find(nums1,target1));

        //Test case2
        int[] nums2={2,5,6,0,0,1,2};
        int target2=3;
        System.out.println(find(nums2,target2));

        //Test case3
        int[] nums3={1,0,1,1,1};
        int target3=0;
        System.out.println(find(nums3,target3));
    }
}


//Solved date:28/12/26
//This problem is similar to Find target in rotated sorted array 33 but here we have duplicates so we need to handle the case when nums[low]==nums[mid]==nums[high]
//This is done using binary search and the time complexity is O(log n) in average case and O(n) in worst case when all elements are same
//Problem link: https://leetcode.com/problems/search-in-rotated-sorted-array-ii/