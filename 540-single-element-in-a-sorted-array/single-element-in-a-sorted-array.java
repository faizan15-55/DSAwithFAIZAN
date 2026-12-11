
class Solution {
    public int singleNonDuplicate(int[] nums) {

        int st = 0;
        int end = nums.length - 1;

        while (st < end) {

            int mid = st + (end - st) / 2;

            // Make mid even
            if (mid % 2 == 1) {
                mid--;
            }

            if (nums[mid] == nums[mid + 1]) {
                // Single element is on the right
                st = mid + 2;
            } else {
                // Single element is on the left (including mid)
                end = mid;
            }
        }

        return nums[st];
    }
}
