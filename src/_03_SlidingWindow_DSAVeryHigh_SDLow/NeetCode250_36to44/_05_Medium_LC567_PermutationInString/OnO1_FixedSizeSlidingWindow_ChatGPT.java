package _03_SlidingWindow_DSAVeryHigh_SDLow.NeetCode250_36to44._05_Medium_LC567_PermutationInString;

public class OnO1_FixedSizeSlidingWindow_ChatGPT {
    public static boolean containsPermutation(int[] s1FreqArr, int[] windowFreqArr) {
        for (int i = 0; i < s1FreqArr.length; i++) {
            if (s1FreqArr[i] != windowFreqArr[i]) {
                return false;
            }
        }
        return true;
    }

    public static boolean checkInclusion(String s1, String s2) {
        int s1FreqArr[] = new int[26];
        int windowFreqArr[] = new int[26];
        int left = 0;
        for (char c : s1.toCharArray()) {
            s1FreqArr[c - 'a']++;
        }
        for (int currIdx = 0; currIdx < s2.length(); currIdx++) {
            windowFreqArr[s2.charAt(currIdx) - 'a']++;
            if (currIdx - left + 1 > s1.length()) {
                windowFreqArr[s2.charAt(left) - 'a']--;
                left++;
            }
            if (containsPermutation(s1FreqArr, windowFreqArr)) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        String s1 = "ab";
        String s2 = "eidbaooo";
        System.out.println(checkInclusion(s1, s2));
    }
}