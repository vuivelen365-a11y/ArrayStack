public class SimpleQueue {
    private int[] queue;
    private int front;
    private int rear;
    private int capacity;
    public SimpleQueue(int size) {
        capacity = size;
        queue = new int[capacity];
        front = 0;
        rear = -1;
    }
    public void enqueue(int value) {
        if (rear == capacity - 1) {
            System.out.println("Queue Overflow! Cannot insert " + value);
            return;
        }
        rear++;
        queue[rear] = value;
        System.out.println(value + " inserted into queue.");
    }
    public int dequeue() {

    if (rear < front) {
        throw new RuntimeException("Queue is empty. Cannot dequeue.");
    }

    int removedValue = queue[front];
    front++;

    return removedValue;
}
    public int peek() {

    if (rear < front) {
        throw new RuntimeException("Queue is empty. Cannot perform peek.");
    }

    return queue[front];
}
public void display() {
    if (rear < front) {
        System.out.println("Queue is empty.");
        return;
    }
    for (int i = front; i <= rear; i++) {
        System.out.print(queue[i] + " ");
    }
    System.out.println();
}
    public static void main(String[] args) {

        SimpleQueue q = new SimpleQueue(5);

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        System.out.println("Front element: " + q.peek());

        System.out.println("Removed element: " + q.dequeue());

        System.out.print("Current queue: ");
        q.display();
    }
}