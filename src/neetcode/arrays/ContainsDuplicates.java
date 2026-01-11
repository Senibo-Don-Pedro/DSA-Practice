package neetcode.arrays;

import java.util.*; // Import everything for convenience in practice

public class ContainsDuplicates {

  public boolean hasDuplicate(int[] nums) {

    //Initialize set
    Set<Integer> set = new HashSet<>();

    /**
     * Create a for loop which will check if the number already is in the set 
     * If there is already a number in the set, return true, else add it to the set
     * 
    */
    for (int n : nums) {

      if (set.contains(n))
        return true;

      set.add(n);
    }

    //Return false if there is no number
    return false;

  }

  // The Main Method (For your local testing)
  public static void main(String[] args) {
    // 1. Create the object
    ContainsDuplicates solver = new ContainsDuplicates();

    // 2. Create test data
    int[] testCase1 = { 1, 2, 3, 1 };
    int[] testCase2 = { 1, 2, 3, 4 };

    // 3. Print results
    System.out.println("Test 1: " + solver.hasDuplicate(testCase1)); // Should be true
    System.out.println("Test 2: " + solver.hasDuplicate(testCase2)); // Should be false

  }
}
