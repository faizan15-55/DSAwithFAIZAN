import java.util.Arrays;

class Solution {
    public int findPairs(int[] nums, int k) {

        if (k < 0) {
            return 0;
        }

        Arrays.sort(nums);

        int count = 0;

        for (int i = 0; i < nums.length - 1; i++) {

            // Skip duplicate elements
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            int target = nums[i] + k;

            if (binarySearch(nums, i + 1, target)) {
                count++;
            }
        }

        return count;
    }

    public boolean binarySearch(int[] nums, int start, int target) {

        int end = nums.length - 1;

        while (start <= end) {

            int mid = start + (end - start) / 2;

            if (nums[mid] == target) {
                return true;
            }

            else if (nums[mid] < target) {
                start = mid + 1;
            }

            else {
                end = mid - 1;
            }
        }

        return false;
    }
}