package _04_BinarySearch_DSAHigh_SDMedium.Neetcode250_44to58._06_Medium_LC875_KokoEatingBananas;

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
            int totalHours = 0;
            // Calculate total totalHours at speed mid
            for (int pile : piles) {
                // totalHours = totalHours + (int) Math.ceil((double) pile / mid);
                // totalHours += (pile + (long) mid - 1) / mid;
                totalHours = totalHours + pile / mid;
                if (pile % mid != 0) {
                    totalHours++;
                }
            }
            if (totalHours < h) {
                result = mid;
                right = mid - 1;
            } else if(totalHours > h) {
                left = mid + 1;
            } else {
                result = mid;
                right = mid - 1;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[] piles = {3, 6, 7, 13};
        int h = 8;
        System.out.println(minEatingSpeed(piles, h));
    }
}