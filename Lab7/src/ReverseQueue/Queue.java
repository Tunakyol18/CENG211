package ReverseQueue;

public class Queue {
    private Node front;
    private Node rear;

    public Queue() {
        front = null;
        rear = null;
    }

    // Step 1: Implement enqueue().
    // Add a new node at the rear of the queue.
    public void enqueue(int value) {
        if (isEmpty()){
            rear = front = new Node(value);
            return;
        }

        rear.next = new Node(value);
        rear = rear.next;
    }

    // Step 2: Implement dequeue().
    // Remove and return the front element.
    public int dequeue() {
        if (isEmpty()){
            return Integer.MIN_VALUE;
        }

        if (rear == front){
            int rtnvalue = rear.data;
            rear = front = null;
            return rtnvalue;
        }

        int value = front.data;
        front = front.next;
        return value;
    }

    // Step 3: Implement isEmpty().
    public boolean isEmpty() {
        return (front == null);
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Empty");
            return;
        }

        Node current = front;

        while (current != null) {
            System.out.print(current.data);

            if (current.next != null) {
                System.out.print(" -> ");
            }

            current = current.next;
        }

        System.out.println();
    }
}