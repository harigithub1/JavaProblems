package _04BinarySearch_DSAHigh_SDMedium.Neetcode250._12_Hard_LC410_SplitArrayLargestSum;

public class OnlogSminusMplus1O1_BinarySearchOnAnswerPlusGreedy {
    public static int splitArray(int[] nums, int k) {
        int left = 0;
        int right = 0;
        // Find the search space
        for (int num : nums) {
            left = Math.max(left, num);
            right += num;
        }
        // Binary search on the maximum allowed subarray sum
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (canSplit(nums, k, mid)) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }

    private static boolean canSplit(int[] nums, int k, int maxSum) {
        int subarrays = 1;
        int currentSum = 0;
        for (int n : nums) {
            if (currentSum + n > maxSum) {
                subarrays++;
                currentSum = n;
                if (subarrays > k) {
                    return false;
                }
            } else {
                currentSum = currentSum + n;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int[] nums = {7, 2, 5, 10, 8};
        int k = 2;
        int result = splitArray(nums, k);
        System.out.println("Minimum Largest Sum: " + result);
    }
}