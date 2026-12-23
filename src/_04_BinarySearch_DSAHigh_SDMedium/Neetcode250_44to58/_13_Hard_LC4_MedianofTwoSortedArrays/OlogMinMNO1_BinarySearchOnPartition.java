package _04_BinarySearch_DSAHigh_SDMedium.Neetcode250_44to58._13_Hard_LC4_MedianofTwoSortedArrays;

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
        int right = m; // The reason we use right = m instead of m-1 is that we are performing binary search on partition positions, not array element indices.
        while (left <= right) {
            // Partition position in nums1
            int partition1Idx = left + (right - left) / 2;
            // Partition position in nums2
            int partition2Idx;
            if ((m + n) % 2 == 1) {
                // Odd total
                partition2Idx = (m + n + 1) / 2 - partition1Idx;
            } else {
                // Even total
                partition2Idx = (m + n) / 2 - partition1Idx;
            }

            // Boundary elements around partitions
            // here we can write int maxLeft1Value = nums1[partition1Idx - 1]; but it will result in arrayIndexOutOfBoundsException if partition1Idx is 0
            // variable = (condition) ? valueIfTrue : valueIfFalse;
            int maxLeft1Value = (partition1Idx == 0)
                    ? Integer.MIN_VALUE
                    : nums1[partition1Idx - 1];
            int minRight1Value = (partition1Idx == m)
                    ? Integer.MAX_VALUE
                    : nums1[partition1Idx];
            int maxLeft2Value = (partition2Idx == 0)
                    ? Integer.MIN_VALUE
                    : nums2[partition2Idx - 1];
            int minRight2Value = (partition2Idx == n)
                    ? Integer.MAX_VALUE
                    : nums2[partition2Idx];

            if (maxLeft1Value > minRight2Value) {
                right = partition1Idx - 1;
            } else if (maxLeft2Value > minRight1Value) {
                left = partition1Idx + 1;
            }
            else if (maxLeft1Value <= minRight2Value &&
                    maxLeft2Value <= minRight1Value) {
                if ((m + n) % 2 == 1) {
                    // Odd total number of elements
                    return Math.max(maxLeft1Value, maxLeft2Value);
                } else {
                    // Even total number of elements
                    return (
                            (double) Math.max(maxLeft1Value, maxLeft2Value) +
                                    (double) Math.min(minRight1Value, minRight2Value)
                    ) / 2.0;
                }
            }
        }
        return 0.0;
    }

    public static void main(String[] args) {
        int[] nums1 = {1, 3, 5, 7};
        int[] nums2 = {2, 4, 6, 8, 9, 10};
        double result = findMedianSortedArrays(nums1, nums2);
        System.out.println("Median: " + result);
    }
}