public class IntSet {
    private int size;
    private int[] array;

    public IntSet() {
        size = 0;
        array = new int[1];
    }

    public int getSize() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean contains(int x) {
        int left = 0;
        int right = size - 1;
        while (left <= right) {
            int mid = (left + right) / 2;
            if (array[mid] == x) {
                return true;
            } else if (array[mid] < x) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return false;
    }

    public void add(int x) {
        if (contains(x)) {
            return;
        }
        if (size == array.length) {
            int[] next = new int[array.length * 2];
            for (int i = 0; i < size; i++) {
                next[i] = array[i];
            }
            array = next;
        }
        int pos = size;
        for (int i = 0; i < size; i++) {
            if (array[i] > x) {
                pos = i;
                break;
            }
        }
        for (int i = size; i > pos; i--) {
            array[i] = array[i - 1];
        }
        array[pos] = x;
        size++;
    }

    public void remove(int x) {
        int index = -1;
        for (int i = 0; i < size; i++) {
            if (array[i] == x) {
                index = i;
                break;
            }
        }
        if (index == -1) {
            return;
        }
        for (int i = index; i < size - 1; i++) {
            array[i] = array[i + 1];
        }
        size--;
    }

    public boolean isSubsetOf(IntSet that) {
        for (int i = 0; i < this.size; i++) {
            if (!that.contains(this.array[i])) {
                return false;
            }
        }
        return true;
    }

    public IntSet union(IntSet that) {
        IntSet result = new IntSet();
        for (int i = 0; i < this.size; i++) {
            result.add(this.array[i]);
        }
        for (int i = 0; i < that.size; i++) {
            result.add(that.array[i]);
        }
        return result;
    }

    public IntSet intersection(IntSet that) {
        IntSet result = new IntSet();
        for (int i = 0; i < this.size; i++) {
            if (that.contains(this.array[i])) {
                result.add(this.array[i]);
            }
        }
        return result;
    }

    public IntSet difference(IntSet that) {
        IntSet result = new IntSet();
        for (int i = 0; i < this.size; i++) {
            if (!that.contains(this.array[i])) {
                result.add(this.array[i]);
            }
        }
        return result;
    }

    public IntSet symmetricDifference(IntSet that) {
        IntSet result = new IntSet();
        for (int i = 0; i < this.size; i++) {
            if (!that.contains(this.array[i])) {
                result.add(this.array[i]);
            }
        }
        for (int i = 0; i < that.size; i++) {
            if (!this.contains(that.array[i])) {
                result.add(that.array[i]);
            }
        }
        return result;
    }

    public int min() {
        return array[0];
    }

    public int max() {
        return array[size - 1];
    }

    public int[] toArray() {
        int[] copy = new int[size];
        for (int i = 0; i < size; i++) {
            copy[i] = array[i];
        }
        return copy;
    }

    @Override
    public String toString() {
        StringBuilder s = new StringBuilder();
        s.append("{");
        for (int i = 0; i < size - 1; i++) {
            s.append(array[i]).append(", ");
        }
        if (size > 0) {
            s.append(array[size - 1]);
        }
        s.append("}");
        return s.toString();
    }
}