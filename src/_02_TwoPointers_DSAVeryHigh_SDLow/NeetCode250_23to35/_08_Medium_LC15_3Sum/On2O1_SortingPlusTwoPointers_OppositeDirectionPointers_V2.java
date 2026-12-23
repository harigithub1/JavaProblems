package _02_TwoPointers_DSAVeryHigh_SDLow.NeetCode250_23to35._08_Medium_LC15_3Sum;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class On2O1_SortingPlusTwoPointers_OppositeDirectionPointers_V2 {
    public static List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        //-4, -1, -1, 0, 1, 2
        List<List<Integer>> listOfList = new ArrayList<>();
        for(int i =0; i< nums.length-2; i++) {
            // This condition skips duplicate values for the fixed pointer i.
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            // Early termination (Because the array is sorted, no valid triplet can exist once the fixed element becomes positive.)
            if (nums[i] > 0) {
                break;
            }
            int l=i+1;
            int r = nums.length-1;
            int target = -nums[i];
            while(l<r) {
                if(nums[l]+nums[r]<target) {
                    l++;
                } else if (nums[l]+nums[r]>target) {
                    r--;
                } else {
                    List<Integer> list = new ArrayList<>();
                    list.add(nums[i]);
                    list.add(nums[l]);
                    list.add(nums[r]);
                    listOfList.add(list);
                    l++;
                    r--;
                    // Skip duplicates
                    while (l < r && nums[l] == nums[l - 1]) {
                        l++;
                    }
                    while (l < r && nums[r] == nums[r + 1]) {
                        r--;
                    }
                }
            }
        }
        return listOfList;
    }
    public static void main(String[] args) {
        int[] nums = {-1, 0, 1, 2, -1, -4};
        System.out.println(threeSum(nums));
    }
}