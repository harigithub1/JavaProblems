package _03_SlidingWindow_DSAVeryHigh_SDLow.NeetCode250_36to44._03_Medium_LC6_LongestSubstringWithoutRepeatingCharacters;

import java.util.HashSet;
import java.util.Set;

public class OnOm_SlidingWindow_NeetCode {
    public static int lengthOfLongestSubstring(String s) {
        Set<Character> set = new HashSet<>();
        int left = 0;
        int maxLength = 0;
        for (int currIdx = 0; currIdx <= s.length()-1; currIdx++) {

            // Check whether the current character already exists in the window.
            // If it exists, the current window becomes INVALID because
            // a substring cannot contain duplicate characters.
            // Continue shrinking the window until it becomes VALID again.
            while (set.contains(s.charAt(currIdx))) {
                /*
                 why does set.remove(s.charAt(left)) work?
                 Because you're not removing based on the Set's index.
                 You're using the string's index. The Set simply searches for the value 'a' and removes it.
                 */
                set.remove(s.charAt(left));

                // Move the left boundary one position forward.
                left++;
            }

            // The window is now VALID (no duplicate characters).
            // Add the current character to expand the window.
            set.add(s.charAt(currIdx));

            // Update maxLength if the current valid window is longer.
            maxLength = Math.max(maxLength, currIdx - left + 1);
        }
        return maxLength;
    }

    public static void main(String[] args) {
        String s = "abcbdeba";
        System.out.println(lengthOfLongestSubstring(s));
    }
}