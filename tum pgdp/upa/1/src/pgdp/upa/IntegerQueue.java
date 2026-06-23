package pgdp.upa;

import java.util.LinkedList;
import java.util.Queue;

public class IntegerQueue {
    // DO NOT MODIFY THIS CLASS

    private final Queue<Integer> queue = new LinkedList<>();

    public void enqueue(int i) {
        queue.offer(i);
    }

    public int dequeue() {
        if (queue.isEmpty()) {
            return Integer.MIN_VALUE;
        }
        return queue.poll();
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }

    public int size() {
        return queue.size();
    }

    @Override
    public String toString() {
        return queue.toString();
    }
}
