package _04_BinarySearch_DSAHigh_SDMedium.Neetcode250_44to58._04_Easy_LC69_SqrtX;

public class OnO1_BinarySearch_LastTruePattern {
    public static int mySqrt(int x) {
        int left = 0;
        int right = x;
        int result = 0;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (mid * mid < x) {
                result = mid;
                left = mid + 1;
            } else if (mid * mid > x) {
                right = mid - 1;
            } else {
                return mid;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int x = 7;
        System.out.println(mySqrt(x));
    }
}