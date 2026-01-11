package playground;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackPractice {
  public static void main(String[] args) {
    System.out.println("--- STACK (DEQUE) PLAYGROUND ---");
    System.out.println();

    // 1. Create a Stack using ArrayDeque
    // NOTE: We use the interface 'Deque' on the left, and 'ArrayDeque' on the right.
    Deque<Integer> stack = new ArrayDeque<>();

    // 2. Pushing items (The "Stack" way)
    // Think of this like stacking plates. 10 is at the bottom.
    stack.push(10);
    stack.push(20);
    stack.push(30);

    System.out.println("Current Stack: " + stack);
    System.out.println();
    // Notice the order when it prints! 30 should be first (at the top of the stack).

    // 3. CHALLENGE: Look at the top item without removing it (Peek)
    // Expected Output: 30
    Integer topOfTheStack = stack.peek();
    
    System.out.println("Top of the stack: " + topOfTheStack);
    System.out.println();


    // 4. CHALLENGE: Remove the top item (Pop)
    // Expected Output: 30
    Integer removeFromTheTop = stack.pop();
    System.out.println("Removed Top of the stack: " + removeFromTheTop);
    System.out.println();
    System.out.println("Current Stack " + stack);
    System.out.println();

    // 5. CHALLENGE: Check if the stack is empty
    Boolean isStackEmpty = stack.isEmpty();
    System.out.println("Is the stack empty?: " + isStackEmpty);
    System.out.println();

    // 6. CHALLENGE: Pop the remaining items until the stack is empty
    while (!stack.isEmpty()) {
      stack.pop();
    }

    System.out.println("Final Stack (Should be empty): " + stack);
  }
}
