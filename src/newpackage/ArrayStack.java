public class ArrayStack {

    private int[] stack;
    private int top;
    private int capacity;

    // Constructor
    public ArrayStack(int size) {
        capacity = size;
        stack = new int[capacity];
        top = -1;
    }

    // Push
    public void push(int value) {
        if (top == capacity - 1) {
            System.out.println("Stack Overflow!");
            return;
        }

        stack[++top] = value;
    }

    // Pop
    public int pop() {
        if (top == -1) {
            System.out.println("Stack is empty.");
            return -1;
        }

        return stack[top--];
    }

    // Peek
    public int peek() {
        if (top == -1) {
            System.out.println("Stack is empty.");
            return -1;
        }

        return stack[top];
    }

    // Check if empty
    public boolean isEmpty() {
        return top == -1;
    }

    // Get size
    public int size() {
        return top + 1;
    }

    // Display stack
    public void display() {
        if (top == -1) {
            System.out.println("Stack is empty.");
            return;
        }

        for (int i = 0; i <= top; i++) {
            System.out.print(stack[i] + " ");
        }

        System.out.println();
    }

    // Main method
    public static void main(String[] args) {

        ArrayStack stack = new ArrayStack(5);

        stack.push(10);
        stack.push(20);

        System.out.println("Stack elements:");
        stack.display();

        System.out.println("Peek: " + stack.peek());
        System.out.println("Pop: " + stack.pop());

        System.out.println("After popping:");
        stack.display();

        System.out.println("Is Empty: " + stack.isEmpty());
        System.out.println("Size: " + stack.size());
    }
}