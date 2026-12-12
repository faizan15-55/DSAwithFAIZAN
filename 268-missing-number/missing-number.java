import java.util.Arrays;

class Solution {
    public int missingNumber(int[] nums) {

        Arrays.sort(nums);

        int st = 0;
        int end = nums.length - 1;

        while (st <= end) {

            int mid = st + (end - st) / 2;

            if (nums[mid] == mid) {
                st = mid + 1;
            } else {
                end = mid - 1;
            }
        }

        return st;
    }
}