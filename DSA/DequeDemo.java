package DSA;

import java.util.ArrayDeque;

import java.util.Deque;

public class DequeDemo {

    public static void main (String[] args) {

        Deque<Integer> stack = new ArrayDeque<>();

        stack.add(10);

        stack.add(20);

        stack.add(30);

        System.out.println(stack.peek());
        System.out.println(stack.pop());
        System.out.println(stack.peek());
        System.out.println(stack.isEmpty());

    }
    
}
