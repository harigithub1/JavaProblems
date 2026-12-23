package _01_ArraysAndHashing_DSAVeryHigh_SDVeryHigh.NeetCode250_01to22._14_Medium_LC271_EncodeAndDecodeStrings;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class _OmPlusnOmPlusn_LengthPrefixedForEncodeTwoPointerParsingForDecode {
    public static String encode(List<String> list) {
        StringBuilder sb = new StringBuilder();
        for (String s : list) {
            sb.append(s.length()).append('#').append(s);
        }
        return sb.toString();
    }

    //using for loop
    public static List<String> decode2(String s) {
        List<String> list = new ArrayList<>();
        for (int i = 0; i < s.length(); i++) {
            int j = i;
            while (s.charAt(j) != '#') {
                j++;
            }
            int length = Integer.parseInt(s.substring(i, j));
            list.add(s.substring(j + 1, j + 1 + length));
            i = j + length;  // for-loop will then do i++
        }
        return list;
    }

    //using while loop
    public static List<String> decode(String s) {
        // input string 5#hello5#world
        List<String> list = new ArrayList<>();
        // using two pointers i, j
        //i points to the start of the length
        int i = 0;
        while (i < s.length()) {
            // j moves forward until it finds '#'
            int j = i;
            //here using s.charAt(j) != '#' instead of str.charAt(i)=='#' so that it works for multi digit string length
            while (s.charAt(j) != '#') {
                j++;
            }
            int length = Integer.parseInt(s.substring(i, j));
            list.add(s.substring(j + 1, j + 1 + length));
            // Move i to the beginning of the next encoded string
            // Example :
            // "5#hello5#world"
            //        ^
            //        next i
            i = j + 1 + length;
        }
        return list;
    }

    public static void main(String[] args) {
        List<String> input = Arrays.asList("hello", "world", "helloworldhello");
        String string = encode(input);
        System.out.println("Encoded: " + string);
        List<String> list = decode2(string);
        System.out.println("Decoded: " + list);
    }
}
/*
Pattern: Serialization & Deserialization (Length-Prefix Encoding)
Technique: Parsing + Two Pointers
Time: O(n)
Space: O(n) for output.
 */