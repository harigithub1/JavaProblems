package _01_ArraysAndHashing_DSAVeryHigh_SDVeryHigh.NeetCode250_01to22._07_Easy_LC027_RemoveElement;

public class OnO1_ReadPointerWritePointer_V1 {
    public static int removeElement(int[] nums, int val) {
        int k = 0; // slow pointer
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != val) {
                nums[k] = nums[i];
                k++;
            }
        }
        return k;
    }
    public static void main(String[] args) {
        int[] nums = {3, 2, 2, 3};
        int val = 3;
        int eleCount = removeElement(nums, val);
        for (int i = 0; i < eleCount; i++) {
            System.out.print(nums[i] + " ");
        }
    }
}