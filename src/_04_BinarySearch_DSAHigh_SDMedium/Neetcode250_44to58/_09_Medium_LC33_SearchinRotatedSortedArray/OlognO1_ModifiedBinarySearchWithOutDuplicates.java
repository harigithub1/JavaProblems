package _04_BinarySearch_DSAHigh_SDMedium.Neetcode250_44to58._09_Medium_LC33_SearchinRotatedSortedArray;

public class OlognO1_ModifiedBinarySearchWithOutDuplicates {
    public static int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;

            // Step 1: Check whether the middle element is the target
            if (nums[mid] == target) {
                return mid;
            }

            // Step 2: Identify which half is sorted
            // If nums[left] < nums[mid], the LEFT half is sorted.
            // Because there is no rotation point between left and mid.
            if (nums[left] < nums[mid]) {

                // Step 3: Check whether the target belongs to the sorted LEFT half.
                //
                // nums[left] <= target : Target is within the left boundary.
                // target < nums[mid]   : Target is before the middle element.
                //
                // Both conditions are true:
                // Target must be in the LEFT half.
                if (target >= nums[left] && target < nums[mid]) {
                    // Eliminate the right half.
                    // Continue searching between left and mid - 1.
                    right = mid - 1;
                } else {
                    // Target is not present in the sorted LEFT half.
                    // Search in the RIGHT half.
                    left = mid + 1;
                }
            }
            // If nums[left] > nums[mid], the LEFT half is not sorted.
            // Therefore, the RIGHT half must be sorted.
            else {
                // Step 4: Check whether the target belongs to the sorted RIGHT half.
                //
                // target > nums[mid] : Target is after the middle element.
                // target <= nums[right] : Target is within the right boundary.
                //
                // Both conditions are true:
                // Target must be in the RIGHT half.
                if (target > nums[mid] && target <= nums[right]) {
                    // Eliminate the left half.
                    // Continue searching between mid + 1 and right.
                    left = mid + 1;
                } else {
                    // Target is not present in the sorted RIGHT half.
                    // Search in the LEFT half.
                    right = mid - 1;
                }
            }
        }
        // Search range is empty.
        // Target does not exist in the array.
        return -1;
    }


    public static void main(String[] args) {
        // Input 1: Left half is sorted, target belongs to left half
        int[] nums = {4, 5, 6, 7, 8, 9, 0, 1, 2};
        int target = 5;

//        // Input 2: Right half is sorted, target belongs to right half
//        int[] nums = {4, 5, 6, 7, 8, 9, 0, 1, 2};
//        int target = 1;

//        // Input 3: Right half sorted → Both pointer movements
//        int[] nums = {7, 8, 9, 10, 11, 0, 1, 2, 3, 4, 5, 6};
//        int target = 3;

        int result = search(nums, target);
        System.out.println("Target index: " + result);
    }
}