package _04_BinarySearch_DSAHigh_SDMedium.Neetcode250_44to58._11_Medium_LC981_TimeBasedKeyValueStore;

public class OlognOn_HashMapPlusBinarySearchRightmostValidElement {
    public static void main(String[] args) {
        TimeMap timeMap = new TimeMap();
        // Insert values
        timeMap.set("foo", "bar", 1);
        timeMap.set("foo", "bar2", 3);
        timeMap.set("foo", "bar", 4);
        timeMap.set("foo", "bar2", 5);
        timeMap.set("foo", "bar2", 7);
        timeMap.set("foo", "bar", 9);

        // Test get operations
        System.out.println("value: " + timeMap.get("foo", 6));
    }
}