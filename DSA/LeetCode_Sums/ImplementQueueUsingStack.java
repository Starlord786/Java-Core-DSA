package DSA.LeetCode_Sums;

import java.util.ArrayDeque;
import java.util.Deque;

public class ImplementQueueUsingStack {

    private final Deque<Integer> inStack = new ArrayDeque<>();

    private final Deque<Integer> outStack = new ArrayDeque<>();

    public ImplementQueueUsingStack() {

    }

    public void push(int x) {

        inStack.push(x);

    }

    public int pop() {

        moveIfNeeded();

        return outStack.pop();

    }

    public int peek() {

        moveIfNeeded();

        return outStack.peek();

    }

    public boolean empty() {

        return inStack.isEmpty() && outStack.isEmpty();

    }

    private void moveIfNeeded() {

        if (outStack.isEmpty()) {

            while (!inStack.isEmpty()) {

                outStack.push(inStack.pop());

            }
        }
    }

    public static void main(String[] args) {

        ImplementQueueUsingStack queue = new ImplementQueueUsingStack();

        queue.push(1);

        queue.push(2);

        System.out.println(queue.peek());  

        System.out.println(queue.pop());   

        System.out.println(queue.empty()); 
        
    }
}
