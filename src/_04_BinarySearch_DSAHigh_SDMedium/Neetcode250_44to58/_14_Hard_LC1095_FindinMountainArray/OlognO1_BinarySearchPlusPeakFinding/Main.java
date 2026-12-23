package _04_BinarySearch_DSAHigh_SDMedium.Neetcode250_44to58._14_Hard_LC1095_FindinMountainArray.OlognO1_BinarySearchPlusPeakFinding;

public class Main {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 3, 1};
        MountainArray mountainArray = new MyMountainArray(arr);
        Solution solution =
                new Solution();
        int result = solution.findInMountainArray(3, mountainArray);
        System.out.println("Target index: " + result);
    }
}