package ReverseQueue;

public class ReverseQueueDemo {

    // Step 5: Implement the recursive method.
    public static void reverseQueue(Queue queue1, Queue queue2) {

        // Base case:
        // If queue1 is empty, stop recursion.
        if (queue1.isEmpty()){
            return;
        }

        // Remove the front element from queue1.
        int removed = queue1.dequeue();

        // Recursive call:
        // Process the remaining elements.
        reverseQueue(queue1, queue2);

        // After recursion returns,
        // insert the removed element into queue2.
        queue2.enqueue(removed);
    }

    public static void main(String[] args) {

        Queue queue1 = new Queue();
        Queue queue2 = new Queue();

        // Step 6: Insert values into queue1.
        queue1.enqueue(10);
        queue1.enqueue(20);
        queue1.enqueue(30);
        queue1.enqueue(40);
        queue1.enqueue(50);

        System.out.println("Original ReverseQueue.Queue:");
        queue1.display();

        // Step 7: Call the recursive method.
        reverseQueue(queue1, queue2);

        System.out.println("\nReversed ReverseQueue.Queue:");
        queue2.display();
    }
}

//1. What would happen if we placed queue2.enqueue(value) before the recursive call?
//it would enqueue the wrong value because value is not the removed element. We must store the
//dequeued element and enqueue it after the recursive call


//2. What is the time complexity?
//The time complexity is O(n) because each element is dequeued
//and enqueued exactly once.