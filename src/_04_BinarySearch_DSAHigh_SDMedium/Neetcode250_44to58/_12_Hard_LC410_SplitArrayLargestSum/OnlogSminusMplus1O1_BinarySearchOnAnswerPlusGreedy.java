package _04_BinarySearch_DSAHigh_SDMedium.Neetcode250_44to58._12_Hard_LC410_SplitArrayLargestSum;

public class OnlogSminusMplus1O1_BinarySearchOnAnswerPlusGreedy {

    /*
    **** refer https://www.youtube.com/watch?v=bcAwHkL7A3A for explanation
     */
    private static boolean canSplit(int[] nums, int k, int maxSum) {

        //
        // Greedy approach to check whether
        // the array can be split using maxSum.
        int noOfSubarrays = 1;
        int currentSum = 0;
        for (int n : nums) {
            if (currentSum + n > maxSum) {
                noOfSubarrays++;
                currentSum = n;
                if (noOfSubarrays > k) {
                    return false;
                }
            } else {
                currentSum = currentSum + n;
            }
        }
        return true;
    }

    public static int splitArray(int[] nums, int k) {
        int left = 0;
        int right = 0;
        for (int n : nums) {
            left = Math.max(left, n);
            right = right + n;
        }
        int result=-1; //Keep result = -1 instead of 0, as a general binary search practice. It makes debugging and identifying an unsuccessful search easier. though 0 is also valid.
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (canSplit(nums, k, mid)) {
                result = mid;
                right = mid-1;
            } else {
                left = mid + 1;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[] nums = {7, 2, 5, 10, 8};
        int k = 2;
        int result = splitArray(nums, k);
        System.out.println("Minimum Largest Sum: " + result);
    }
}