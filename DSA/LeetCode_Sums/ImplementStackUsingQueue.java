    package DSA.LeetCode_Sums;

    import java.util.Queue;

    import java.util.ArrayDeque;


    public class ImplementStackUsingQueue {

        private final Queue <Integer> queue = new ArrayDeque<>();

        public ImplementStackUsingQueue() {

        }

        
        public void push(int x) {
            
            queue.offer(x);

            int rotations = queue.size() - 1;

            for (int i = 0; i < rotations; i++) {

                queue.offer(queue.poll());

            }

        }
        
        public int pop() {
            
            return queue.peek();

        }
        
        public int top() {

            return queue.poll();
            
        }
        
        public boolean empty() {

            return queue.isEmpty();
            
        }

        public static void main(String[] args) {

            ImplementStackUsingQueue stack = new ImplementStackUsingQueue();

            stack.push(1);

            stack.push(2);

            System.out.println(stack.top()); 

            System.out.println(stack.pop()); 

            System.out.println(stack.empty()); 

        }
    }
