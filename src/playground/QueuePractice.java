package playground;

import java.util.LinkedList;
import java.util.Queue;

public class QueuePractice {
  public static void main(String[] args) {
    // 1. Create a Queue
    // Note: 'Queue' is the Interface, 'LinkedList' is the implementation.
    Queue<String> queue = new LinkedList<>();

    // 2. Add people to the line (Enqueue)
    // usage: offer() adds to the BACK of the line.
    queue.offer("Alice");
    queue.offer("Bob");
    queue.offer("Charlie");

    System.out.println("Current queue: " + queue);
    // Output should be [Alice, Bob, Charlie]
    // Alice is at the front (Head), Charlie is at the back (Tail).

    // 3. CHALLENGE: See who is first in line without removing them
    System.out.println("Currently at the front of the queue is: " + queue.peek());

    // 4. CHALLENGE: Serve the first person (Remove them)
    // Hint: Use .poll()
    System.out.println("Currently served: " + queue.poll());

    System.out.println("Current queue: " + queue);

    // 5. CHALLENGE: Check if the queue is empty
    System.out.println("Is the queue empty? " + queue.isEmpty());

    // 6. Loop through the queue
    // This simulates everyone waiting.
    System.out.println();

    System.out.println("--- Waiting List ---");

    for (String string : queue) {
      System.out.println(string + " is waiting");
    }

    System.out.println();
    
    // Check size of queue 
    System.out.println("Current size of the queue is: " + queue.size());
  }
}
