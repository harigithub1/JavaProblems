package _04BinarySearch_DSAHigh_SDMedium.Neetcode250._11_Medium_LC981_TimeBasedKeyValueStore;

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

    public String get(String key, int timestamp) {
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
        // Initially empty because we may not find any valid timestamp.
        String result = "";

        // Binary search to find the RIGHTMOST valid timestamp.
        // We need the largest timestamp that is <= requested timestamp.
        while (left <= right) {
            int mid = left + (right - left) / 2;

            // Check whether the middle timestamp is <= requested timestamp.
            if (list.get(mid).timestamp <= timestamp) {

                // Current timestamp is valid.
                // Save its corresponding value as the current best answer.
                result = list.get(mid).value;

                // Search the right half because a larger valid timestamp
                // might exist there, giving us a better answer.
                left = mid + 1;
            } else {

                // Current timestamp is greater than the requested timestamp.
                // It is invalid, and all timestamps to its right are also
                // greater because the list is sorted.
                // Therefore, search the left half.
                right = mid - 1;
            }
        }

        // Return the value associated with the largest valid timestamp.
        // If no valid timestamp exists, result remains "".
        return result;
    }
}