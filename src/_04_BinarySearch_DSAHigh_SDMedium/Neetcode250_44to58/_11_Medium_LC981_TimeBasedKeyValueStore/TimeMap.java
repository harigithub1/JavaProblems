package _04_BinarySearch_DSAHigh_SDMedium.Neetcode250_44to58._11_Medium_LC981_TimeBasedKeyValueStore;

import java.util.*;

class TimeMap {

    // HashMap stores:
    // Key -> List of Pair objects
    // Example: "foo" -> [("bar", 1), ("bar2", 4)]
    Map<String, List<Pair>> map;

    // Pair class stores a value along with its timestamp.
    // Each Pair represents one set() operation.
    class Pair {
        String value;
        int timestamp;
        Pair(String value, int timestamp) {
            this.value = value;
            this.timestamp = timestamp;
        }
    }

    public TimeMap() {
        map = new HashMap<>();
    }

    public void set(String key, String value, int timestamp) {

        // If the key does not exist, create a new empty ArrayList.
        // putIfAbsent() does nothing if the key already exists.
        // The ArrayList will hold multiple Pair objects for this key.
        map.putIfAbsent(key, new ArrayList<>());

        // Retrieve the ArrayList associated with the key.
        // Create a new Pair containing the value and timestamp.
        // Add that Pair object to the ArrayList.
        //
        // Example:
        // set("foo", "bar", 1);
        // foo -> [("bar", 1)]
        //
        // set("foo", "bar2", 4);
        // foo -> [("bar", 1), ("bar2", 4)]
        map.get(key).add(new Pair(value, timestamp));
    }

    public String get(String key, int target) {
        if (!map.containsKey(key)) {
            return "";
        }

        // Retrieve the list of Pair objects associated with the key.
        // Timestamps in this list are sorted in ascending order
        // because set() calls are guaranteed to have increasing timestamps.
        List<Pair> list = map.get(key);

        // Initialize binary search pointers.
        int left = 0;
        int right = list.size() - 1;

        // Stores the best valid answer found so far.
        // Initially empty because we may not find any valid target.
        String result = "";

        // Binary search to find the RIGHTMOST valid target.
        // We need the largest target that is <= requested target.
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (list.get(mid).timestamp < target) {
                result = list.get(mid).value;
                left = mid + 1;
            } else if(list.get(mid).timestamp > target){
                right = mid - 1;
            } else {
                result = list.get(mid).value;
            }
        }

        // Return the value associated with the largest valid target.
        // If no valid target exists, result remains "".
        return result;
    }
}