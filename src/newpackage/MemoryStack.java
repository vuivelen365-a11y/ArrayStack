public class MemoryStack {
    private int[] stack;
    private int top;
    private int capacity;
    public MemoryStack(int size) {
        capacity = size;
        stack = new int[capacity];
        top = -1;
    }
    public void push(int value) {
        if (top == capacity - 1) {
            System.out.println("Stack Overflow! Cannot push " + value);
            return;
        }
        top++;
        stack[top] = value;
        System.out.println(value + " pushed into stack.");
    }
    public int pop() {

        if (isEmpty()) {
            throw new RuntimeException("Stack Underflow! Cannot pop.");
        }
        int value = stack[top];
        top--;
        return value;
    }
    public int peek() {

        if (isEmpty()) {
            throw new RuntimeException("Stack is empty. Cannot perform peek.");
        }

        return stack[top];
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public void display() {

        if (isEmpty()) {
            System.out.println("Stack is empty.");
            return;
        }

        for (int i = top; i >= 0; i--) {
            System.out.print(stack[i] + " ");
        }

        System.out.println();
    }

    public static void main(String[] args) {

        MemoryStack stack = new MemoryStack(5);

        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.print("Stack elements: ");
        stack.display();

        System.out.println("Top element: " + stack.peek());

        System.out.println("Popped element: " + stack.pop());

        System.out.print("Stack after pop: ");
        stack.display();
    }
}