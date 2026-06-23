package pgdp.upa;

import java.util.Deque;
import java.util.LinkedList;

public class IntegerStack {
    // DO NOT MODIFY THIS CLASS

    private final Deque<Integer> stack = new LinkedList<>();

    public boolean isEmpty() {
        return stack.isEmpty();
    }

    public void push(int i) {
        stack.push(i);
    }

    public int pop() {
        if (stack.isEmpty()) {
            return Integer.MIN_VALUE;
        }
        return stack.pop();
    }

    public int peek() {
        if (stack.isEmpty()) {
            return Integer.MIN_VALUE;
        }
        return stack.peek();
    }

    public int size() {
        return stack.size();
    }

    @Override
    public String toString() {
        return stack.toString();
    }
}
