package _04_BinarySearch_DSAHigh_SDMedium.Neetcode250_44to58._14_Hard_LC1095_FindinMountainArray.OlognO1_BinarySearchPlusPeakFinding;

public class MyMountainArray implements MountainArray {
    private int[] arr;
    public MyMountainArray(int[] arr) {
        this.arr = arr;
    }
    @Override
    public int get(int index) {
        return arr[index];
    }
    @Override
    public int length() {
        return arr.length;
    }
}