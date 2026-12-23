package _03_SlidingWindow_DSAVeryHigh_SDLow.NeetCode250_36to44._04_Medium_LC424_LongestRepeatingCharacterReplacement;

public class OnO1_SlidingWindow_chatGPT {
    public static int characterReplacement(String s, int k) {
        int[] freqArr = new int[26];
        int left = 0;
        int maxFreq = 0;
        int maxLength = 0;
        for (int currIdx = 0; currIdx < s.length(); currIdx++) {
            freqArr[s.charAt(currIdx) - 'A']++;
            maxFreq = Math.max(maxFreq, freqArr[s.charAt(currIdx) - 'A']);

            // currIdx - left + 1 - maxFreq => Characters that must be replaced
            if (currIdx - left + 1 - maxFreq > k) {
                freqArr[s.charAt(left) - 'A']--;
                left++;
            }
            maxLength = Math.max(maxLength, currIdx - left + 1);
        }
        return maxLength;
    }

    public static void main(String[] args) {
        String s = "AABABBA";
        int k = 1;
        System.out.println(characterReplacement(s, k));
    }
}