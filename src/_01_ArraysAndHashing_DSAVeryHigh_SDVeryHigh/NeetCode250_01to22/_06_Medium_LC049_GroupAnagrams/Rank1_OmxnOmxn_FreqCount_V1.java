package _01_ArraysAndHashing_DSAVeryHigh_SDVeryHigh.NeetCode250_01to22._06_Medium_LC049_GroupAnagrams;

import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

public class Rank1_OmxnOmxn_FreqCount_V1 {
    public static List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for (String s : strs) {
            int[] keyArr = new int[26];
            for (char c : s.toCharArray()) {
                keyArr[c - 'a']++;
            }
            String key = Arrays.toString(keyArr);
            map.putIfAbsent(key, new ArrayList<>());
            map.get(key).add(s);
        }
        return new ArrayList<>(map.values());
    }

    public static void main(String[] args) {
        String[] strs = {"eat", "tea", "tan", "ate", "nat", "bat"};
        System.out.println(groupAnagrams(strs));
    }
}

/*
| Approach        | Time           | Space    | Interview Rating |
| --------------- | -------------- | -------- | ---------------- |
| Sorting         | O(N × K log K) | O(N × K) | ⭐⭐⭐⭐⭐            |
| Frequency Count | O(N × K)       | O(N × K) | ⭐⭐⭐⭐⭐⭐           |
 */