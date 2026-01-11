package playground;

// import java.util.Collections;
import java.util.PriorityQueue;
import java.util.Queue;

public class PriorityQueuePractice {
  public static void main(String[] args) {
    Queue<String> queue = new PriorityQueue<>();
    // Queue<String> queue = new PriorityQueue<>(Collections.reverseOrder());
    
    queue.offer("Alex");
    queue.offer("Cathy");
    queue.offer("Zeno");
    queue.offer("Dickinson");
    queue.offer("Eve");
    while (!queue.isEmpty()) {
      System.out.println(queue.poll());
    }
  }
}
