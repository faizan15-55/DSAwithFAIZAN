
class Solution {
    public int findNthDigit(int n) {

        long digitLength = 1;
        long count = 9;
        long start = 1;

        // Step 1: Find the digit-length group
        while (n > digitLength * count) {
            n -= digitLength * count;

            digitLength++;
            count *= 10;
            start *= 10;
        }

        // Step 2: Find the actual number
        long number = start + (n - 1) / digitLength;

        // Step 3: Find the required digit position
        int index = (int) ((n - 1) % digitLength);

        String result = String.valueOf(number);

        return result.charAt(index) - '0';
    }
}
