package playground;

import java.util.HashSet;
import java.util.Set;

public class HashSetPractice {
    public static void main(String[] args) {
        System.out.println("--- HASHSET PLAYGROUND ---");

        // 1. Create a HashSet
        // Note: We use the interface 'Set' on the left
        Set<String> vipList = new HashSet<>();

        // 2. Add items
        vipList.add("Alice");
        vipList.add("Bob");
        vipList.add("Charlie");
        
        // 3. The Duplicate Test
        // CHALLENGE: Try to add "Alice" again.
        // It will NOT throw an error, but it returns 'false' and won't add it.
        boolean addedAgain = vipList.add("Alice");
        System.out.println("Was Alice added again? " + addedAgain); // Should be false

        System.out.println("Current List: " + vipList);
        // Note: The order might be random! Sets are unordered.

        // 4. CHALLENGE: Check if "David" is on the list (contains)
        System.out.println(vipList.contains("David"));

        // 5. CHALLENGE: Remove "Bob" from the list
        vipList.remove("Bob");

        // 6. CHALLENGE: Check how many people are on the list (size)
        System.out.println(vipList.size());

        // 7. Loop through the Set
        // Since there is no .get(i), you MUST use a foreach loop.
        System.out.println("--- VIPs ---");
        for (String name : vipList) {
            System.out.println(name);
        }
    }
}