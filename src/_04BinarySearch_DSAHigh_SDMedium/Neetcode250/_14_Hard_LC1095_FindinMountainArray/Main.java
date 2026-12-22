package _04BinarySearch_DSAHigh_SDMedium.Neetcode250._14_Hard_LC1095_FindinMountainArray;

public class Main {

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5, 3, 1};

        MountainArray mountainArray = new MyMountainArray(arr);

        OlognO1_BinarySearchPlusPeakFinding solution =
                new OlognO1_BinarySearchPlusPeakFinding();

        int result = solution.findInMountainArray(3, mountainArray);

        System.out.println("Target index: " + result);
    }
}