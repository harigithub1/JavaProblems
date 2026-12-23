package _04_BinarySearch_DSAHigh_SDMedium.Neetcode250_44to58._07_Medium_LC1011_CapacityToShipPackagesWithinDDays;

public class OnlogsO1_BinarySearchOnAnswer {

    //We are finding the minimum ship capacity (weight limit) required to ship all packages within 5 days.

    public static int shipWithinDays(int[] weights, int days) {
        int left = 0;
        int right = 0;
        // Minimum capacity = maximum package weight
        // Maximum capacity = sum of all package weights
        for (int w : weights) {
            left = Math.max(left, w);
            right = right + w;
        }
        int result = right;
        // 5 6 7 8 9 10 11 12 13 14 15 initially
        while (left <= right) {
            int mid = left + (right - left) / 2; //mid=10 initially
            int requiredDays = 1; // Number of days required to ship all packages.
            int currentLoad = 0; // Total weight loaded onto the ship for the current day.
            for (int w : weights) {
                if (currentLoad + w > mid) {
                    requiredDays++;
                    currentLoad = 0;
                }
                currentLoad = currentLoad + w;
            }
            if (requiredDays < days) {
                result = mid;
                right = mid - 1;
            } else if (requiredDays > days) {
                left = mid + 1;
            } else {
                result = mid;
                right = mid - 1;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[] weights = {1, 2, 3, 4, 5};
        int days = 3;
        int result = shipWithinDays(weights, days);
        System.out.println("Minimum Ship Capacity: " + result);
    }
}