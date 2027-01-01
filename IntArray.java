public class IntArray {
    private int size;
    private int[] data;

    public IntArray() {
        size = 0;
        data = new int[1];
    }

    public IntArray(int[] array) {
        size = array.length;
        data = new int[array.length == 0 ? 1 : array.length];
        for (int i = 0; i < array.length; i++) {
            data[i] = array[i];
        }
    }

    public IntArray(IntArray array) {
        size = array.size;
        data = new int[array.data.length];
        for (int i = 0; i < array.size; i++) {
            data[i] = array.data[i];
        }
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int getSize() {
        return size;
    }

    public int getCapacity() {
        return data.length;
    }

    public void addLast(int x) {
        if (size == data.length) {
            int[] buffer = new int[data.length * 2];
            for (int i = 0; i < size; i++) {
                buffer[i] = data[i];
            }
            data = buffer;
        }
        data[size] = x;
        size++;
    }

    public void addFirst(int x) {
        if (size == data.length) {
            int[] buffer = new int[data.length * 2];
            for (int i = 0; i < size; i++) {
                buffer[i] = data[i];
            }
            data = buffer;
        }
        for (int i = size; i > 0; i--) {
            data[i] = data[i - 1];
        }
        data[0] = x;
        size++;
    }

    public void add(int i, int x) {
        if (size == data.length) {
            int[] buffer = new int[data.length * 2];
            for (int k = 0; k < size; k++) {
                buffer[k] = data[k];
            }
            data = buffer;
        }
        for (int k = size; k > i; k--) {
            data[k] = data[k - 1];
        }
        data[i] = x;
        size++;
    }

    public int get(int i) {
        return data[i];
    }

    public void set(int i, int x) {
        data[i] = x;
    }

    public int removeFirst() {
        int removed = data[0];
        for (int i = 0; i < size - 1; i++) {
            data[i] = data[i + 1];
        }
        size--;
        return removed;
    }

    public int removeLast() {
        size--;
        return data[size];
    }

    public int remove(int i) {
        int removed = data[i];
        for (int k = i; k < size - 1; k++) {
            data[k] = data[k + 1];
        }
        size--;
        return removed;
    }

    public int indexOf(int x) {
        for (int i = 0; i < size; i++) {
            if (data[i] == x) {
                return i;
            }
        }
        return -1;
    }

    public IntArray clone() {
        return new IntArray(this);
    }

    public void reverse() {
        int left = 0;
        int right = size - 1;
        while (left < right) {
            int temp = data[left];
            data[left] = data[right];
            data[right] = temp;
            left++;
            right--;
        }
    }

    public void removeDuplicates() {
        int newSize = 0;
        for (int i = 0; i < size; i++) {
            boolean alreadyExists = false;
            for (int j = 0; j < newSize; j++) {
                if (data[j] == data[i]) {
                    alreadyExists = true;
                    break;
                }
            }
            if (!alreadyExists) {
                data[newSize] = data[i];
                newSize++;
            }
        }
        size = newSize;
    }

    @Override
    public String toString() {
        StringBuilder s = new StringBuilder();
        s.append("[");
        for (int i = 0; i < size - 1; i++) {
            s.append(data[i]).append(", ");
        }
        if (size > 0) {
            s.append(data[size - 1]);
        }
        s.append("]");
        return s.toString();
    }
}