package playground;

import java.util.LinkedList;

/*
 * =================================================================================
 * DOUBLY LINKED LIST CHEAT SHEET
 * =================================================================================
 * * WHAT IS IT?
 * -----------
 * A LinkedList is a chain of "Nodes" where each node holds data and points to
 * its neighbors. Java's built-in LinkedList is DOUBLY linked, meaning it knows
 * who is "Next" and who is "Previous".
 * * * VISUALIZATION:
 * --------------
 * NULL <- [Prev | Data | Next] <-> [Prev | Data | Next] -> NULL
 * * * ADVANTAGES (Why use it?):
 * -------------------------
 * 1. Dynamic Size: It grows/shrinks instantly. No "resizing" lag like ArrayList.
 * 2. Super Fast Insert/Delete at Ends: O(1) to add/remove from Head or Tail.
 * (Great for Stacks and Queues).
 * 3. Efficient Deletion: If you are already at a node, you can delete it 
 * without shifting the rest of the list.
 * * * DISADVANTAGES (Why avoid it?):
 * ------------------------------
 * 1. Slow Access: O(N) to find an item. To get index 500, you must walk 
 * past 0, 1, 2... 499. (ArrayList does this in O(1)).
 * 2. Memory Heavy: Stores 2 extra pointers (Next/Prev) for every single item.
 * * * TIME COMPLEXITY:
 * ----------------
 * Access (get):  O(N)  (Avoid using .get() inside loops!)
 * Insert Head:   O(1)
 * Insert Tail:   O(1)
 * Search:        O(N)
 * =================================================================================
 */

public class LinkedListPractice {

    public static void main(String[] args) {
        
        System.out.println("--- LINKED LIST PRACTICE ---");

        // 1. Create a Doubly Linked List
        LinkedList<String> list = new LinkedList<>();

        // 2. Standard Adding (Adds to the end)
        list.add("Apple");
        list.add("Banana");
        list.add("Cherry");
        System.out.println("Initial List: " + list);

        // 3. The "Special" Methods (O(1) Speed)
        // These are the main reasons we use LinkedList over ArrayList!
        list.addFirst("START"); // Adds to index 0 instantly
        list.addLast("END");    // Adds to the very back instantly
        
        System.out.println("After First/Last: " + list);

        // 4. Stack Behavior (LIFO - Last In, First Out)
        // You can use a LinkedList as a Stack!
        list.push("Pancake"); // Puts it at the very front
        list.pop();           // Removes the very front "Pancake"

        // 5. Queue Behavior (FIFO - First In, First Out)
        // You can use a LinkedList as a Queue!
        list.offer("Customer"); // Adds to the back
        list.poll();            // Removes from the front ("START")

        // 6. Removing Items
        list.removeFirst(); // Removes the first item
        list.removeLast();  // Removes the last item
        list.remove("Banana"); // Removes a specific object (Scans list to find it)

        // 7. Getting Items (WARNING: SLOW)
        // .get(i) has to start at 0 and walk to 'i'.
        String item = list.get(1); 
        System.out.println("Item at index 1: " + item);

        // 8. The Correct Way to Loop
        // NEVER use a normal for-loop with .get(i) because it becomes O(N^2) speed.
        // ALWAYS use this "For-Each" loop or an Iterator.
        System.out.println("--- LOOPING CORRECTLY ---");
        for (String s : list) {
            System.out.println(s);
        }
        
        // 9. Methods you might need occasionally
        System.out.println("Size: " + list.size());
        System.out.println("Contains Cherry? " + list.contains("Cherry"));
        list.clear(); // Deletes everything
        System.out.println("Empty? " + list.isEmpty());
    }
}