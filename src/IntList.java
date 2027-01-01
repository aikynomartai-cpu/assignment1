public class IntList {
    int size;
    Node head;
    Node tail; // last node, makes addLast O(1)

    public IntList(){
        size = 0;
        head = null;
        tail = null;
    }

    // creates a list from the elements of an array
    public IntList(int [] array){
        addAll(array);
    }

    public int getSize() {
        return size;
    }

    public boolean isEmpty(){
        return size == 0;
    }

    public void addFirst(int x){
        head = new Node(x,head);
        if (tail == null) {
            tail = head;
        }
        size++;
    }

    public void addLast(int x){
        Node last = new Node(x,null);
        if (head==null){
            head = last;
        } else {
            tail.next = last;
        }
        tail = last;
        size++;
    }

    @Override
    public String toString() {
        StringBuilder s = new StringBuilder("head->");
        Node i = head;
        while(i!=null){
            s.append(i.x);
            s.append("->");
            i=i.next;
        }
        s.append("null");
        return s.toString();
    }

    // returns the node at position i
    private Node getNode(int i){
        if (i < 0 || i >= size) {
            throw new IndexOutOfBoundsException("Index: " + i);
        }
        Node current = head;
        for (int j = 0; j < i; j++) {
            current = current.next;
        }
        return current;
    }

    public void add(int i, int x){
        if (i < 0 || i > size) {
            throw new IndexOutOfBoundsException("Index: " + i);
        }
        if (i == 0) {
            addFirst(x);
        } else if (i == size) {
            addLast(x);
        } else {
            Node prev = getNode(i - 1);
            prev.next = new Node(x, prev.next);
            size++;
        }
    }

    public int removeFirst(){
        if (isEmpty()) {
            throw new IllegalStateException("List is empty");
        }
        int removed = head.x;
        head = head.next;
        if (head == null) {
            tail = null;
        }
        size--;
        return removed;
    }

    public int removeLast(){
        if (isEmpty()) {
            throw new IllegalStateException("List is empty");
        }
        return remove(size - 1);
    }

    public int remove(int i){
        if (i == 0) {
            return removeFirst();
        }
        Node prev = getNode(i - 1);
        if (prev.next == null) {
            throw new IndexOutOfBoundsException("Index: " + i);
        }
        int removed = prev.next.x;
        prev.next = prev.next.next;
        if (prev.next == null) {
            tail = prev;
        }
        size--;
        return removed;
    }

    public int get(int i){
        return getNode(i).x;
    }

    // sets the element at position i to x and returns the old value
    public int set(int i, int x){
        Node node = getNode(i);
        int old = node.x;
        node.x = x;
        return old;
    }

    // reverses the list in-place (re-arranges the links)
    public void reverse(){
        Node prev = null;
        Node current = head;
        tail = head;
        while (current != null) {
            Node next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        head = prev;
    }

    // removes all elements that are equal to x
    public void removeElements(int x){
        Node prev = null;
        Node current = head;
        while (current != null) {
            if (current.x == x) {
                if (prev == null) {
                    head = current.next;
                } else {
                    prev.next = current.next;
                }
                size--;
            } else {
                prev = current;
            }
            current = current.next;
        }
        tail = prev;
    }

    // appends all elements from the array in the same order they appear in the array
    public void addAll(int [] array){
        for (int i = 0; i < array.length; i++) {
            addLast(array[i]);
        }
    }

    // coverts the list to an array of values
    public int[] toArray(){
        int[] result = new int[size];
        Node current = head;
        for (int i = 0; i < size; i++) {
            result[i] = current.x;
            current = current.next;
        }
        return result;
    }

    class Node{
        int x;
        Node next;
        Node(int x, Node next){
            this.x = x;
            this.next = next;
        }
    }

    static void main() {
        IntList list = new IntList();
        System.out.println(list);
        list.addFirst(5);
        list.addLast(7);
        list.addLast(3);
        System.out.println(list);
    }
}