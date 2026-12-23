package _01_ArraysAndHashing_DSAVeryHigh_SDVeryHigh.NeetCode250_01to22._13_Medium_LC347_TopKFrequentElements;

import java.util.*;

public class Rank2_OnOnlogn_ListSort_TwoOrMoreElementsCouldHaveSameFrequencies {
    public static int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int n : nums) {
            map.put(n, map.getOrDefault(n, 0) + 1);
        }

        List<int[]> list = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            list.add(new int[]{entry.getKey(), entry.getValue()});
        }
        list.sort((a, b) -> b[1] - a[1]);

        int[] arr = new int[k];
        for (int i = 0; i < k; i++) {
            arr[i] = list.get(i)[0];
        }
        return arr;
    }

    public static void main(String[] args) {
        int[] nums = {1, 1, 1, 2, 2, 3};
        int k = 2;
        System.out.println(Arrays.toString(topKFrequent(nums, k)));
    }
}