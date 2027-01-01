public class IntList {
    int size;
    Node head;

    public IntList() {
        size = 0;
        head = null;
    }

    public IntList(int[] array) {
        size = 0;
        head = null;
        addAll(array);
    }

    public int getSize() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void addFirst(int x) {
        head = new Node(x, head);
        size++;
    }

    public void addLast(int x) {
        Node last = new Node(x, null);
        if (head == null) {
            head = last;
        } else {
            Node cur = head;
            while (cur.next != null) {
                cur = cur.next;
            }
            cur.next = last;
        }
        size++;
    }

    public void add(int i, int x) {
        if (i == 0) {
            addFirst(x);
            return;
        }
        Node cur = head;
        for (int k = 0; k < i - 1; k++) {
            cur = cur.next;
        }
        cur.next = new Node(x, cur.next);
        size++;
    }

    public int removeFirst() {
        int val = head.x;
        head = head.next;
        size--;
        return val;
    }

    public int removeLast() {
        if (head.next == null) {
            int val = head.x;
            head = null;
            size--;
            return val;
        }
        Node cur = head;
        while (cur.next.next != null) {
            cur = cur.next;
        }
        int val = cur.next.x;
        cur.next = null;
        size--;
        return val;
    }

    public int remove(int i) {
        if (i == 0) {
            return removeFirst();
        }
        Node prev = head;
        for (int k = 0; k < i - 1; k++) {
            prev = prev.next;
        }
        int val = prev.next.x;
        prev.next = prev.next.next;
        size--;
        return val;
    }

    public int get(int i) {
        Node cur = head;
        for (int k = 0; k < i; k++) {
            cur = cur.next;
        }
        return cur.x;
    }

    public int set(int i, int x) {
        Node cur = head;
        for (int k = 0; k < i; k++) {
            cur = cur.next;
        }
        int old = cur.x;
        cur.x = x;
        return old;
    }

    public void reverse() {
        Node prev = null;
        Node cur = head;
        while (cur != null) {
            Node next = cur.next;
            cur.next = prev;
            prev = cur;
            cur = next;
        }
        head = prev;
    }

    public void removeElements(int x) {
        while (head != null && head.x == x) {
            head = head.next;
            size--;
        }
        Node cur = head;
        while (cur != null && cur.next != null) {
            if (cur.next.x == x) {
                cur.next = cur.next.next;
                size--;
            } else {
                cur = cur.next;
            }
        }
    }

    public void addAll(int[] array) {
        for (int i = 0; i < array.length; i++) {
            addLast(array[i]);
        }
    }

    public int[] toArray() {
        int[] res = new int[size];
        Node cur = head;
        for (int i = 0; i < size; i++) {
            res[i] = cur.x;
            cur = cur.next;
        }
        return res;
    }

    @Override
    public String toString() {
        StringBuilder s = new StringBuilder("head->");
        Node i = head;
        while (i != null) {
            s.append(i.x).append("->");
            i = i.next;
        }
        s.append("null");
        return s.toString();
    }

    class Node {
        int x;
        Node next;

        Node(int x, Node next) {
            this.x = x;
            this.next = next;
        }
    }
}