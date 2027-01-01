public interface IntStack {
    void push(int x);
    int pop();
    int peek();
    boolean empty();
}

public interface IntQueue {
    void enqueue(int x);
    int dequeue();
    int peek();
    boolean empty();
}

public class IntArrayStack implements IntStack {
    private IntArray stack;

    public IntArrayStack() {
        stack = new IntArray();
    }

    public void push(int x) {
        stack.addLast(x);
    }

    public int pop() {
        return stack.removeLast();
    }

    public int peek() {
        return stack.get(stack.getSize() - 1);
    }

    public boolean empty() {
        return stack.isEmpty();
    }

    @Override
    public String toString() {
        return stack.toString();
    }
}

public class IntListQueue implements IntQueue {
    private IntList queue;

    public IntListQueue() {
        queue = new IntList();
    }

    public void enqueue(int x) {
        queue.addLast(x);
    }

    public int dequeue() {
        return queue.removeFirst();
    }

    public int peek() {
        return queue.get(0);
    }

    public boolean empty() {
        return queue.isEmpty();
    }

    @Override
    public String toString() {
        return queue.toString();
    }
}

public class IntQueueStack implements IntStack {
    private IntQueue q1;
    private IntQueue q2;

    public IntQueueStack() {
        q1 = new IntListQueue();
        q2 = new IntListQueue();
    }

    public void push(int x) {
        q2.enqueue(x);
        while (!q1.empty()) {
            q2.enqueue(q1.dequeue());
        }
        IntQueue temp = q1;
        q1 = q2;
        q2 = temp;
    }

    public int pop() {
        return q1.dequeue();
    }

    public int peek() {
        return q1.peek();
    }

    public boolean empty() {
        return q1.empty();
    }

    @Override
    public String toString() {
        return q1.toString();
    }
}

public class IntStackQueue implements IntQueue {
    private IntStack s1;
    private IntStack s2;

    public IntStackQueue() {
        s1 = new IntArrayStack();
        s2 = new IntArrayStack();
    }

    public void enqueue(int x) {
        s1.push(x);
    }

    public int dequeue() {
        if (s2.empty()) {
            while (!s1.empty()) {
                s2.push(s1.pop());
            }
        }
        return s2.pop();
    }

    public int peek() {
        if (s2.empty()) {
            while (!s1.empty()) {
                s2.push(s1.pop());
            }
        }
        return s2.peek();
    }

    public boolean empty() {
        return s1.empty() && s2.empty();
    }

    @Override
    public String toString() {
        return s1.toString();
    }
}