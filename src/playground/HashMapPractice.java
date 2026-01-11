package playground;

import java.util.HashMap;
import java.util.Map;

public class HashMapPractice {
  public static void main(String[] args) {
    System.out.println("--- HASHMAP PLAYGROUND ---");

    // 1. Create a HashMap
    // Key: String (Name), Value: Integer (Age)
    Map<String, Integer> ages = new HashMap<>();

    // 2. Put data
    ages.put("Alice", 25);
    ages.put("Bob", 30);
    ages.put("Charlie", 35);

    System.out.println("Initial Map: " + ages);

    // 3. CHALLENGE: Update "Alice" to be 26 (Just put it again!)
    ages.put("Alice", 26);

    // 4. CHALLENGE: Get Bob's age and print it
    int bobsAge = ages.get("Bob");
    System.out.println("Bob's age is: " + bobsAge);

    // 5. THE INTERVIEW SAVER: .getOrDefault()
    // Scenario: You want David's age, but he might not be in the map.
    // Instead of returning 'null', return 0.
    int davidAge = ages.getOrDefault("David", 0);
    System.out.println("David's Age: " + davidAge);

    // 6. CHALLENGE: Check if the map contains the key "Charlie"
    boolean containName = ages.containsKey("Charlie");

    System.out.println("Does this contain the requested name?: " + containName);

    // 7. CHALLENGE: Loop through the map
    // This syntax is tricky to remember. Try to write a loop that prints every name.
    System.out.println("--- All People ---");
    for (String name : ages.keySet()) {
      System.out.println(name + " is " + ages.get(name));
    }

    // 8. CHALLENGE: Remove "Bob" from the map
    ages.remove("Bob");

    System.out.println("Final Map: " + ages);
  }
}
