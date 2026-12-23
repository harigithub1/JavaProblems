package _03_SlidingWindow_DSAVeryHigh_SDLow.NeetCode250_36to44._02_Easy_LC121_BestTimetoBuyandSellStock;

public class OnO1_NotSlidingwindow_TwoPointers {
    //Neetcode
    public static int maxProfit(int[] nums) {
        int left = 0;
        int maxProfit = 0;
        for (int currIdx = 1; currIdx < nums.length; currIdx++) {
            if (nums[left] < nums[currIdx]) {
                maxProfit = Math.max(maxProfit, nums[currIdx] - nums[left]);
            } else {
                left = currIdx;
                // or we can do left++ too instead of left = currIdx;
            }
        }
        return maxProfit;
    }

    public static void main(String args[]) {
        int[] prices = {7, 1, 5, 3, 6, 4};
        System.out.println(maxProfit(prices));
    }
}