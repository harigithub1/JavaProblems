package _04BinarySearch_DSAHigh_SDMedium.Neetcode250._13_Hard_LC4_MedianofTwoSortedArrays;

public class OlogMinMNO1_BinarySearchOnPartition {
    /*
    *** refer https://www.youtube.com/watch?v=F9c7LpRZWVQ take u forward video for explanation ***
     */
    public static double findMedianSortedArrays(int[] nums1, int[] nums2) {

        // Always binary search on the smaller array
        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }

        int m = nums1.length;
        int n = nums2.length;
        int left = 0;
        int right = m;
        while (left <= right) {

            // Partition position in nums1
            int partition1 = left + (right - left) / 2;
            // Partition position in nums2
            int partition2 = (m + n + 1) / 2 - partition1;

            // Boundary elements around partitions
            // variable = (condition) ? valueIfTrue : valueIfFalse;
            int maxLeft1 = (partition1 == 0)
                    ? Integer.MIN_VALUE
                    : nums1[partition1 - 1];
            int minRight1 = (partition1 == m)
                    ? Integer.MAX_VALUE
                    : nums1[partition1];
            int maxLeft2 = (partition2 == 0)
                    ? Integer.MIN_VALUE
                    : nums2[partition2 - 1];
            int minRight2 = (partition2 == n)
                    ? Integer.MAX_VALUE
                    : nums2[partition2];

            // Correct partition found
            if (maxLeft1 <= minRight2 &&
                    maxLeft2 <= minRight1) {

                // Odd total number of elements
                if ((m + n) % 2 == 1) {
                    return Math.max(maxLeft1, maxLeft2);
                }

                // Even total number of elements
                return (
                        Math.max(maxLeft1, maxLeft2) +
                                (double) Math.min(minRight1, minRight2)
                ) / 2.0;
            }

            // Move partition1 to the left
            else if (maxLeft1 > minRight2) {
                right = partition1 - 1;
            }

            // Move partition1 to the right
            else {
                left = partition1 + 1;
            }
        }
        return 0.0;
    }

    public static void main(String[] args) {
        int[] nums1 = {1, 3, 8};
        int[] nums2 = {2, 4, 9};
        double result = findMedianSortedArrays(nums1, nums2);
        System.out.println("Median: " + result);
    }
}