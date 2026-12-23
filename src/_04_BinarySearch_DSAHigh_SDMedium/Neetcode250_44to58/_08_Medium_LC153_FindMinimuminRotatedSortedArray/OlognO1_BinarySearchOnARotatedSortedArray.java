package _04_BinarySearch_DSAHigh_SDMedium.Neetcode250_44to58._08_Medium_LC153_FindMinimuminRotatedSortedArray;

public class OlognO1_BinarySearchOnARotatedSortedArray {
    public static int findMin(int[] nums) {
        int left = 0;
        int right = nums.length - 1;
        int result = nums[0];
        while (left <= right) {
            int mid = left + (right - left) / 2;

            // CASE 1: Current search range is already sorted.
            // In a sorted range, the smallest element is at left.
            // No need to search further.
            if (nums[left] <= nums[right]) {
                result = Math.min(result, nums[left]);
                return result;
            }

            // CASE 2: Minimum is at or before mid.
            // nums[mid] < nums[left] means the rotation point (here for the input 5, 6, 1, 2, 3, 4 rotation point is 1)
            // is between left and mid (including mid).
            // Therefore, minimum lies in [left, mid].
            if(nums[mid] < nums[left]) {
                // Save mid because it could be the minimum.
                result = Math.min(result, nums[mid]);

                // mid is already considered, so eliminate it
                // and search the remaining left portion.
                right = mid - 1;
            } else {
                // CASE 3: Left portion [left, mid] is sorted.
                // Since the entire range is rotated (CASE 1 failed),
                // the rotation point and minimum must be to the right of mid.

                // Save the smallest element of the sorted left portion.
                result = Math.min(result, nums[left]);

                // Eliminate the sorted left portion.
                left = mid + 1;
            }
        }
        return result;
    }

    public static void main(String[] args) {
//        int[] nums = {5, 6, 1, 2, 3, 4}; //Minimum in left half → Move right pointer left
//        int[] nums = {3, 4, 5, 6, 1, 2}; //Minimum in right half → Move left pointer right
        int[] nums ={3, 4, 5, 1, 2};
        System.out.println("Minimum element: " + findMin(nums));
    }
}