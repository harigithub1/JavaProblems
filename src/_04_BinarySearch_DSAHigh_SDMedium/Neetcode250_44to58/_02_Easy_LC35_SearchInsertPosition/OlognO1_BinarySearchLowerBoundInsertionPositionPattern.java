package _04_BinarySearch_DSAHigh_SDMedium.Neetcode250_44to58._02_Easy_LC35_SearchInsertPosition;

public class OlognO1_BinarySearchLowerBoundInsertionPositionPattern {
    public static int searchInsert(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] < target) {
                left = mid + 1;
            } else if (nums[mid] > target) {
                right = mid - 1;
            } else {
                return mid;
            }
        }
        return left;
    }
    public static void main(String[] args){
        int[] nums = {1,3,5,6};
//        int target = 5;
        int target = 2;
        System.out.println(searchInsert(nums,target));
    }
}