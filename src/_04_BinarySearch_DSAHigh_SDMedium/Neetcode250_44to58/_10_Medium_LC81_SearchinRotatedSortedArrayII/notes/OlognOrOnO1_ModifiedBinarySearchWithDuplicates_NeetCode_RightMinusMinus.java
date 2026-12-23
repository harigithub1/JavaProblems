package _04_BinarySearch_DSAHigh_SDMedium.Neetcode250_44to58._10_Medium_LC81_SearchinRotatedSortedArrayII.notes;

public class OlognOrOnO1_ModifiedBinarySearchWithDuplicates_NeetCode_RightMinusMinus {
    public static boolean search(int[] nums, int target) {
        int left = 0, right = nums.length - 1;
        while (left <= right) {
            int m = left + (right - left) / 2;
            if (nums[m] == target) {
                return true;
            }
            if (nums[right] > nums[m]) { // Right portion is sorted
                if (nums[m] < target && target <= nums[right]) {
                    left = m + 1;
                } else {
                    right = m - 1;
                }
            } else if (nums[right] < nums[m]) { // Left portion is sorted
                if (nums[left] <= target && target < nums[m]) {
                    right = m - 1;
                } else {
                    left = m + 1;
                }
            } else {
                // nums[right] == nums[m]
                // We already know nums[m] != target.
                right--;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int[] nums = {2, 5, 6, 0, 0, 1, 2};
        int target = 0;
        boolean result = search(nums, target);
        System.out.println(result); // true
    }
}