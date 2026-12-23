package _02_TwoPointers_DSAVeryHigh_SDLow.NeetCode250_23to35._11_Medium_LC11_ContainerWithMostWater;

public class OnO1_TwoPointers_OppositeDirectionPointers {
    public static int maxArea(int[] nums) {
        int l = 0;
        int r = nums.length - 1;
        int maxArea = 0;
        while (l < r) {

            int length;
            if (nums[l] < nums[r]) {
                length = nums[l];
            } else {
                length = nums[r];
            }
            // or we can use: int length = Math.min(heights[l], heights[r]);

            maxArea = Math.max(maxArea, length * (r - l)); //r - l is width
            if (nums[l] < nums[r]) {
                l++;
            } else {
                r--;
            }
        }
        return maxArea;
    }

    public static void main(String[] args) {
        int[] height = {1, 8, 6, 2, 5, 4, 8, 3, 7};
        System.out.println(maxArea(height));
    }
}