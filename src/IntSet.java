public class IntSet {
    private int size;
    private int [] array;

    public IntSet(){
        size = 0;
        array = new int [1];
    }

    public int getSize() {
        return size;
    }

    public boolean isEmpty(){
        return size == 0;
    }

    // binary search: returns the position of x,
    // or the position where x should be inserted
    private int findPosition(int x){
        int left = 0;
        int right = size;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (array[mid] < x) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }

    // add x to the set
    public void add(int x){
        int pos = findPosition(x);
        if (pos < size && array[pos] == x) {
            return; // x is already in the set
        }
        if (size == array.length) {
            int[] buffer = new int[array.length * 2];
            for (int i = 0; i < size; i++) {
                buffer[i] = array[i];
            }
            array = buffer;
        }
        for (int i = size; i > pos; i--) {
            array[i] = array[i - 1];
        }
        array[pos] = x;
        size++;
    }

    // removes x from the set
    public void remove(int x){
        int pos = findPosition(x);
        if (pos == size || array[pos] != x) {
            return; // x is not in the set
        }
        for (int i = pos; i < size - 1; i++) {
            array[i] = array[i + 1];
        }
        size--;
    }

    // returns true if x belongs to the set
    // returns false otherwise
    public boolean contains(int x){
        int pos = findPosition(x);
        return pos < size && array[pos] == x;
    }

    // returns true if this set is a subset of that set
    public boolean isSubsetOf(IntSet that){
        for (int i = 0; i < size; i++) {
            if (!that.contains(array[i])) {
                return false;
            }
        }
        return true;
    }

    // return the mathematical union of this set with that set
    public IntSet union(IntSet that){
        IntSet result = new IntSet();
        int i = 0;
        int j = 0;
        while (i < size && j < that.size) {
            if (array[i] < that.array[j]) {
                result.add(array[i]);
                i++;
            } else if (array[i] > that.array[j]) {
                result.add(that.array[j]);
                j++;
            } else {
                result.add(array[i]);
                i++;
                j++;
            }
        }
        while (i < size) {
            result.add(array[i]);
            i++;
        }
        while (j < that.size) {
            result.add(that.array[j]);
            j++;
        }
        return result;
    }

    // return the mathematical union of this set with that set
    public IntSet intersection(IntSet that){
        IntSet result = new IntSet();
        int i = 0;
        int j = 0;
        while (i < size && j < that.size) {
            if (array[i] < that.array[j]) {
                i++;
            } else if (array[i] > that.array[j]) {
                j++;
            } else {
                result.add(array[i]);
                i++;
                j++;
            }
        }
        return result;
    }

    // return the difference of this and that sets
    // this - that
    public IntSet difference(IntSet that){
        IntSet result = new IntSet();
        int i = 0;
        int j = 0;
        while (i < size && j < that.size) {
            if (array[i] < that.array[j]) {
                result.add(array[i]);
                i++;
            } else if (array[i] > that.array[j]) {
                j++;
            } else {
                i++;
                j++;
            }
        }
        while (i < size) {
            result.add(array[i]);
            i++;
        }
        return result;
    }

    // return the symmetric difference of this and that sets
    // this - that
    public IntSet symmetricDifference(IntSet that){
        IntSet result = new IntSet();
        int i = 0;
        int j = 0;
        while (i < size && j < that.size) {
            if (array[i] < that.array[j]) {
                result.add(array[i]);
                i++;
            } else if (array[i] > that.array[j]) {
                result.add(that.array[j]);
                j++;
            } else {
                i++;
                j++;
            }
        }
        while (i < size) {
            result.add(array[i]);
            i++;
        }
        while (j < that.size) {
            result.add(that.array[j]);
            j++;
        }
        return result;
    }

    @Override
    public String toString() {
        StringBuilder s = new StringBuilder();
        s.append("{");
        for (int i = 0; i < size-1; i++) {
            s.append(array[i]+", ");
        }
        if (size>0){
            s.append(array[size-1]);
        }
        s.append("}");
        return s.toString();
    }

    // returns the minimum element of the set
    public int min(){
        if (isEmpty()) {
            throw new IllegalStateException("Set is empty");
        }
        return array[0];
    }

    // returns the maximum element of the set
    public int max(){
        if (isEmpty()) {
            throw new IllegalStateException("Set is empty");
        }
        return array[size - 1];
    }

    // returns the set as an int[] array
    public int[] toArray(){
        int[] result = new int[size];
        for (int i = 0; i < size; i++) {
            result[i] = array[i];
        }
        return result;
    }

    static void main() {

    }
}
