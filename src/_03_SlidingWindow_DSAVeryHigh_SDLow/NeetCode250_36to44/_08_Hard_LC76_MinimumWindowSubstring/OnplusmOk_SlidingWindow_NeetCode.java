package _03_SlidingWindow_DSAVeryHigh_SDLow.NeetCode250_36to44._08_Hard_LC76_MinimumWindowSubstring;

import java.util.HashMap;
import java.util.Map;

public class OnplusmOk_SlidingWindow_NeetCode {
    public static String minWindowSubString(String s, String t) {
        if (t.isEmpty()) return "";
        Map<Character, Integer> tFreqMap = new HashMap<>();
        for (char c : t.toCharArray()) {
            tFreqMap.put(c, tFreqMap.getOrDefault(c, 0) + 1);
        }
        Map<Character, Integer> winFreqMap = new HashMap<>();
        int need = tFreqMap.size(); //How many distinct characters do I need to satisfy?
        int have = 0; //How many distinct required characters have I currently satisfied?
        int minLength = Integer.MAX_VALUE; //minLength is the smallest valid window length found so far.
        // Store the smallest valid window
        int minLeftIdx = 0;
        int minRightIdx = 0;
        int left = 0;
        for (int currIdx = 0; currIdx < s.length(); currIdx++) {
            winFreqMap.put(s.charAt(currIdx), winFreqMap.getOrDefault(s.charAt(currIdx), 0) + 1);

            // here winFreqMap.get(s.charAt(currIdx)).equals(tFreqMap.get(s.charAt(currIdx))) is used to handle edge case of duplicate characters in t
            if (tFreqMap.containsKey(s.charAt(currIdx)) && winFreqMap.get(s.charAt(currIdx)).equals(tFreqMap.get(s.charAt(currIdx)))) {
                have++;
            }

            //if current window is valid enter while
            while (have == need) {
                //Now we want to make it smaller.

                //save the current valid winFreqMap
                if ((currIdx - left + 1) < minLength) {
                    minLength = currIdx - left + 1;
                    //Because the final answer is a substring of s, and knowing only its length isn't enough to know which characters to return we are storing left and currIdx to return substring
                    minLeftIdx = left;
                    minRightIdx = currIdx;
                }

                // If the leftmost character is required by t and its current window
                // frequency is equal to the required frequency, removing it will make
                // its frequency insufficient. Therefore, decrement have.
                if(tFreqMap.containsKey(s.charAt(left))&&winFreqMap.get(s.charAt(left))<=tFreqMap.get(s.charAt(left))){
                    have--;
                }
                // Remove the leftmost character from the current window.
                winFreqMap.put(s.charAt(left),winFreqMap.get(s.charAt(left))-1);
                // Move the left boundary forward to shrink the window.
                left++;
            }
        }
        return minLength == Integer.MAX_VALUE ? "" : s.substring(minLeftIdx, minRightIdx + 1);
    }

    public static void main(String[] args) {
        String s = "ADOBECODEBANC";
        String t = "ABC";
        System.out.println(minWindowSubString(s, t));
    }
}