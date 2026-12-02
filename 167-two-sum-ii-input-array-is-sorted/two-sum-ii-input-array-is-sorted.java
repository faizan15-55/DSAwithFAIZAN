class Solution {
    public  int[] twoSum(int[] nums, int target) {
          int[] ans = {-1, -1};
          int start = 0;
          int end = nums.length-1;
          while (start<end) {
              int mid = start + (end - start)/2;
              if(nums[start] + nums[end] > target){
                 end--;
              }
              else if(nums[start] + nums[end] < target){
                  start++;
              } else {
                  return new int[]{start +1, end +1}; // since the array is one indexed based
              }


          }
          return new int[]{-1, -1};
    }
}