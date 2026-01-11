package playground;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ListPractice {

  public static void main(String[] args) {
    System.out.println("--- LIST PLAYGROUND ---");

    // 1. Create an ArrayList of Integers
    List<Integer> numbers = new ArrayList<>();

    //NOTE: Creating an immutable list
    // List<Integer> numbers =  List.of(1, 2, 3, 4, 5);

    // 2. Add numbers: 10, 20, 30
    numbers.add(30);
    numbers.add(20);
    numbers.add(10);
   
    System.out.println("After Adding: " + numbers);

    // 3. CHALLENGE: Add the number 5 at index 0 (The beginning)
    numbers.addFirst(5);

    //NOTE: This can also be implemented this way to add at a random index
    // numbers.add(2,20);

    // 4. CHALLENGE: Check if the list contains 20 (Print true/false)
    boolean doesItContainNumber20 = numbers.contains(20);
    System.out.println(String.format("Contains the number? %s", doesItContainNumber20));

    // 5. CHALLENGE: Get the size of the list
    System.out.println("Size of the items in the list: " + numbers.size());

    // 6. CHALLENGE: Remove the number at index 2
    System.out.println("Number Removed: " + numbers.remove(2));

    // 7. Sort the list (Use Collections.sort)
    Collections.sort(numbers);

    System.out.println("Final Result: " + numbers);

  }
}
