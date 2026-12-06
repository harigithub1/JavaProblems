package _03SlidingWindow_DSAVeryHigh_SDLow.NeetCode250._08_Hard_LC76_MinimumWindowSubstring;

import java.util.HashMap;
import java.util.Map;

public class OnplusmOk_SlidingWindow_NeetCode {
    public static String minWindowSubString(String s, String t) {
        if (t.isEmpty()) return "";
        Map<Character, Integer> tFreqMap = new HashMap<>();
        for (char c : t.toCharArray()) {
            tFreqMap.put(c, tFreqMap.getOrDefault(c, 0) + 1);
        }

        Map<Character, Integer> windowFreqMap = new HashMap<>();
        int need = tFreqMap.size(); //How many distinct characters do I need to satisfy?
        int have = 0; //How many distinct required characters have I currently satisfied?

        /*
        res stores:
        res[0] → start index
        res[1] → end index
         */
        int[] res = {-1, -1};
        int minLength = Integer.MAX_VALUE; //minLength is the smallest valid window length found so far.
        int left = 0;
        for (int currIdx = 0; currIdx < s.length(); currIdx++) {
            windowFreqMap.put(s.charAt(currIdx), windowFreqMap.getOrDefault(s.charAt(currIdx), 0) + 1);

            // here windowFreqMap.get(s.charAt(currIdx)).equals(tFreqMap.get(s.charAt(currIdx))) is used to handle edge case of duplicate characters in t
            if (tFreqMap.containsKey(s.charAt(currIdx)) && windowFreqMap.get(s.charAt(currIdx)).equals(tFreqMap.get(s.charAt(currIdx)))) {
                have++;
            }

            //if current window is valid enter while
            while (have == need) {
                //Now we want to make it smaller.

                //save the current valid windowFreqMap
                if ((currIdx - left + 1) < minLength) {
                    minLength = currIdx - left + 1;
                    //Because the final answer is a substring of s, and knowing only its length isn't enough to know which characters to return we are storing left and currIdx to return substring
                    res[0] = left;
                    res[1] = currIdx;
                }

                //Remove the leftmost character
                //shrinking
                char windowLeftChar = s.charAt(left);
                windowFreqMap.put(windowLeftChar, windowFreqMap.get(windowLeftChar) - 1);
                left++;

                //Check if shrinking made the window invalid. if its invalid, have decrements and then have and need will become different and while loop will exit
                //here if t has no duplicate values then we can write the second condition as : windowFreqMap.get(windowLeftChar) < 1
                if (tFreqMap.containsKey(windowLeftChar) && windowFreqMap.get(windowLeftChar) < tFreqMap.get(windowLeftChar)) {
                    have--;
                }
            }
        }
        return minLength == Integer.MAX_VALUE ? "" : s.substring(res[0], res[1] + 1);
    }

    public static void main(String[] args) {
        String s = "ADOBECODEBANC";
        String t = "ABC";
        System.out.println(minWindowSubString(s, t));
    }
}