package _02_TwoPointers_DSAVeryHigh_SDLow.NeetCode250_23to35._12_Medium_LC881_BoatsToSavePeople;

import java.util.Arrays;

public class OnlognOn_TwoPointers_OppositeDirectionPointers_Greedy {
    public static int getMinBoats(int[] nums, int limit) {
        Arrays.sort(nums); // 1, 2, 2, 3
        int l = 0;
        int r = nums.length - 1;
        int count = 0;
        while (l <= r) {
            if (nums[l] + nums[r] <= limit) {
                l++;
            }
            count++;
            r--;
        }
        return count;
    }

    public static void main(String[] args) {
        int[] people = {3, 2, 2, 1}; // 1, 2, 2, 3
        int limit = 3;
        System.out.println(getMinBoats(people, limit));
    }
}