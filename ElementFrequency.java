import java.util.HashMap;
import java.util.Map;

public class ElementFrequency {
    public static void main(String[] args) {
        int[] nums = {4, 2, 4, 5, 2, 3, 4};

        // 1. Create a HashMap to store <Element, Frequency>
        Map<Integer, Integer> freqMap = new HashMap<>();

        // 2. Loop through the array and update counts
        for (int num : nums) {
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }

        // 3. Print the frequencies
        for (Map.Entry<Integer, Integer> entry : freqMap.entrySet()) {
            System.out.println(entry.getKey() + " appears " + entry.getValue() + " times");
        }
    }
}


