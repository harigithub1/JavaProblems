package _04_BinarySearch_DSAHigh_SDMedium.Neetcode250_44to58._10_Medium_LC81_SearchinRotatedSortedArrayII.notes;

public class OlognOrOnO1_ModifiedBinarySearchWithDuplicates_ChatGPT {
    public static boolean search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                return true;
            }
            // When left, mid and right elements are equal,
            // we cannot determine which half is sorted.
            //
            // Example: [1, 0, 1, 1, 1]
            //
            // So, eliminate the duplicate elements from both ends.
            // This may reduce the search space by only one element
            // on each side, resulting in O(n) in the worst case.
            /* in below if condition
            *****Our objective is to identify at least one sorted half. Duplicates within that half are perfectly fine.***
             */
            if (nums[left] == nums[mid] &&
                    nums[mid] == nums[right]) {
                left++;
                right--;
            }
            // Left half is sorted.
            // We can determine this because nums[left] <= nums[mid].
            else if (nums[left] <= nums[mid]) {
                // Check whether the target lies within the sorted
                // left half: [left, mid).
                //
                // mid is excluded because nums[mid] was already checked.
                if (target >= nums[left] &&
                        target < nums[mid]) {
                    // Target belongs to the left half.
                    // Discard the right half.
                    right = mid - 1;
                } else {
                    // Target does not belong to the left half.
                    // Search in the right half.
                    left = mid + 1;
                }
            }
            // Otherwise, the right half must be sorted.
            else {
                // Check whether the target lies within the sorted
                // right half: (mid, right].
                //
                // mid is excluded because nums[mid] was already checked.
                if (target > nums[mid] &&
                        target <= nums[right]) {
                    // Target belongs to the right half.
                    // Discard the left half.
                    left = mid + 1;
                } else {
                    // Target does not belong to the right half.
                    // Search in the left half.
                    right = mid - 1;
                }
            }
        }
        // Target was not found.
        return false;
    }

    public static void main(String[] args) {
        int[] nums = {2, 5, 6, 0, 0, 1, 2};
        int target = 0;
        boolean result = search(nums, target);
        System.out.println(result); // true
    }
}