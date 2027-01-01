public class IntDeque {
    private int size;
    private int front;
    private int[] array;

    public IntDeque() {
        size = 0;
        front = 0;
        array = new int[1];
    }

    public IntDeque(int capacity) {
        size = 0;
        front = 0;
        array = new int[capacity];
    }

    public void addFirst(int x) {
        if (size == array.length) {
            int[] next = new int[array.length * 2];
            for (int i = 0; i < size; i++) {
                next[i] = array[(front + i) % array.length];
            }
            array = next;
            front = 0;
        }
        front = (front - 1 + array.length) % array.length;
        array[front] = x;
        size++;
    }

    public int peekFirst() {
        return array[front];
    }

    public int removeFirst() {
        int val = array[front];
        front = (front + 1) % array.length;
        size--;
        return val;
    }

    public void addLast(int x) {
        if (size == array.length) {
            int[] next = new int[array.length * 2];
            for (int i = 0; i < size; i++) {
                next[i] = array[(front + i) % array.length];
            }
            array = next;
            front = 0;
        }
        int rear = (front + size) % array.length;
        array[rear] = x;
        size++;
    }

    public int peekLast() {
        int rear = (front + size - 1) % array.length;
        return array[rear];
    }

    public int removeLast() {
        int rear = (front + size - 1) % array.length;
        int val = array[rear];
        size--;
        return val;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int getSize() {
        return size;
    }

    public int[] toArray() {
        int[] res = new int[size];
        for (int i = 0; i < size; i++) {
            res[i] = array[(front + i) % array.length];
        }
        return res;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(array[(front + i) % array.length]);
        }
        sb.append("]");
        return sb.toString();
    }
}