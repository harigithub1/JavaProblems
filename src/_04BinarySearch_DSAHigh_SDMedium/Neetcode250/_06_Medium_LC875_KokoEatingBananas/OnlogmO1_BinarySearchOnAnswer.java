package _04BinarySearch_DSAHigh_SDMedium.Neetcode250._06_Medium_LC875_KokoEatingBananas;

public class OnlogmO1_BinarySearchOnAnswer {
    public static int minEatingSpeed(int[] piles, int h) {
        int left = 1;
        int right = 0;
        // Maximum pile determines maximum possible speed
        for (int pile : piles) {
            right = Math.max(right, pile);
        }
        int result = right;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            int hours = 0;
            // Calculate total hours at speed mid
            for (int pile : piles) {
//                hours = hours + (int) Math.ceil((double) pile / mid);
                hours = hours + pile / mid;
                if (pile % mid != 0) {
                    hours++;
                }
            }
            if (hours <= h) {
                result = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[] piles = {3, 6, 7, 11};
        int h = 8;
        System.out.println(minEatingSpeed(piles, h));
    }
}