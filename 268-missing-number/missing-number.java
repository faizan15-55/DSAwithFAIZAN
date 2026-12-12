
class Solution {
    public int missingNumber(int[] nums) {

        // Arrays.sort(nums);

        // int st = 0;
        // int end = nums.length - 1;

        // while (st <= end) {

        //     int mid = st + (end - st) / 2;

        //     if (nums[mid] == mid) {
        //         st = mid + 1;
        //     } else {
        //         end = mid - 1;
        //     }
        // }

        // return st;
        int n =  nums.length;
        int sum = 0;
        for(int i = 0; i<nums.length;i++) {
           sum  += nums[i];
        }
        int actualSum = n*(n+1)/2;

        return actualSum - sum;
    }
}