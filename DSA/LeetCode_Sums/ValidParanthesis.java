package DSA.LeetCode_Sums;

import java.util.Deque;

import java.util.ArrayDeque;

public class ValidParanthesis {

    public static boolean isValid(String s) {

        Deque <Character> stack = new ArrayDeque<>();

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (ch == '(' || ch == '{' || ch == '[') {

                stack.push(ch);

            }

            else {

                if (stack.isEmpty()) return false;

                char open = stack.pop();

                if (ch == ')' && open != '(') return false;
                if (ch == '}' && open != '{') return false;
                if (ch == ']' && open != '[') return false;

            }

        }

        return stack.isEmpty();

    }

    public static void main (String[] args) {

        String s = "(]";

        System.out.println(isValid(s));

    }
    
}
