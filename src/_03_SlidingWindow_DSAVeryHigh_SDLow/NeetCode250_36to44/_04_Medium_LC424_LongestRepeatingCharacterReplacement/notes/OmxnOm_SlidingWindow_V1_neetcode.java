package _03_SlidingWindow_DSAVeryHigh_SDLow.NeetCode250_36to44._04_Medium_LC424_LongestRepeatingCharacterReplacement.notes;

import java.util.HashSet;
import java.util.Set;

public class OmxnOm_SlidingWindow_V1_neetcode {
    public static int characterReplacement(String s, int k) {
        int maxLength = 0;
        Set<Character> set = new HashSet<>();
        //find unique characters
        for (char c : s.toCharArray()) {
            set.add(c);
        }
        //for each unique character
        for (char c : set) {
            int count = 0;
            int left = 0;
            for (int currIdx = 0; currIdx < s.length(); currIdx++) {
                if (s.charAt(currIdx) == c) {
                    count++;
                }
                // below while loop is to shrink the window
                // here currIdx - l + 1 is the window size
                // "(currIdx - l + 1) - count" means window size - number of A's
                // "(currIdx - l + 1) - count" means window size - number of A's in next for each iteration
                //(currIdx - l + 1) - count > k : The number of characters I need to replace to turn this entire window into c is greater than the number of replacements I'm allowed (k)
                while ((currIdx - left + 1) - count > k) {
                    if (s.charAt(left) == c) {
                        count--;
                    }
                    left++;
                }
                maxLength = Math.max(maxLength, currIdx - left + 1);
            }
        }
        return maxLength;
    }

    public static void main(String[] args) {
        String s = "AABABBA";
        int k = 1;
        System.out.println(characterReplacement(s, k));
    }
}