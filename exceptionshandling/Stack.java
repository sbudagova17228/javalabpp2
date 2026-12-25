package exceptionshandling;

import java.util.Arrays;

public class Stack {
    private int[] data;
    private int top;
    private int capacity;

    public Stack(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive.");
        }
        this.capacity = capacity;
        this.data = new int[capacity];
        this.top = -1;
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == capacity - 1;
    }

    public int size() {
        return top + 1;
    }

    public void push(int value) throws StackFullException {
        if (isFull()) {
            throw new StackFullException("Cannot push " + value + ": stack is full.");
        }
        data[++top] = value;
    }

    public int pop() throws StackEmptyException {
        if (isEmpty()) {
            throw new StackEmptyException("Cannot pop: stack is empty.");
        }
        return data[top--];
    }

    public int peek() throws StackEmptyException {
        if (isEmpty()) {
            throw new StackEmptyException("Cannot peek: stack is empty.");
        }
        return data[top];
    }

    @Override
    public String toString() {
        return Arrays.toString(Arrays.copyOfRange(data, 0, top + 1));
    }

    public static void main(String[] args) {
        Stack stack = new Stack(3);

        try {
            stack.pop();
        } catch (StackEmptyException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        try {
            stack.peek();
        } catch (StackEmptyException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        try {
            stack.push(10);
            stack.push(20);
            stack.push(30);
            System.out.println("Stack: " + stack);
            System.out.println("Peek: " + stack.peek());
            System.out.println("Pop: " + stack.pop());
            System.out.println("Stack after pop: " + stack);
            stack.push(40);
            System.out.println("Stack: " + stack);
            stack.push(50);
        } catch (StackFullException | StackEmptyException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }
}