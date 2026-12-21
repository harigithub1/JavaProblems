package _04BinarySearch_DSAHigh_SDMedium.Neetcode250._11_Medium_LC981_TimeBasedKeyValueStore;

public class OlognOn_HashMapPlusBinarySearchRightmostValidElement {
    public static void main(String[] args) {
        TimeMap timeMap = new TimeMap();
        // Insert values
        timeMap.set("foo", "bar", 1);
        timeMap.set("foo", "bar2", 4);
        // Test get operations
        System.out.println("value: " + timeMap.get("foo", 1));
        System.out.println("value: " + timeMap.get("foo", 3));
        System.out.println("value: " + timeMap.get("foo", 4));
        System.out.println("value: " + timeMap.get("foo", 5));
        System.out.println("value: " + timeMap.get("foo", 0));
    }
}