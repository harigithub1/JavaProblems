package _04_BinarySearch_DSAHigh_SDMedium.Neetcode250_44to58._03_Easy_LC374_GuessNumberHigherOrLower;

public class OlognO1_BinarySearch_SearchSpaceReduction {
    // Secret number
    static int secret = 6;

    // Guess API implementation
    public static int guess(int num) {
        if (num > secret) {
            return -1;  // Guess is higher
        } else if (num < secret) {
            return 1;   // Guess is lower
        } else {
            return 0;   // Correct guess
        }
    }

    // Binary Search
    public static int guessNumber(int n) {
        int left = 1;
        int right = n;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if ((guess(mid) == 1)) { // or we can use if (0 < guess(mid))
                left = mid + 1;
            } else if (guess(mid) == -1) { // or we can use if (0 > guess(mid))
                right = mid - 1;
            } else {
                return mid;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int n = 10;
        System.out.println(guessNumber(n));
    }
}