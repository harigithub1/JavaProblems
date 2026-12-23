package _04_BinarySearch_DSAHigh_SDMedium.Neetcode250_44to58._01_Easy_LC704_BinarySearch;

public class OlognO1_DivideandConquer {
    public static int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2; // avoids overflow
            if (nums[mid] < target) {
                left = mid + 1;   // search right half
            } else if (nums[mid] > target) {
                right = mid - 1;  // search left half
            } else {
                return mid;
            }
        }
        return -1; // target not found
    }

    public static void main(String args[]) {
        int[] nums = {-1, 0, 3, 5, 9, 12}; //sorted array
        int target = 9;
        System.out.println(search(nums, target));
    }
}