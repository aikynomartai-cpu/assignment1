public class IntStackQueue implements IntQueue{
    private IntStack s1, s2;

    public IntStackQueue(){
        s1 = new IntArrayStack();
        s2 = new IntArrayStack();
    }

    // if s2 is empty, moves all elements from s1 to s2
    // so that the oldest element is on top of s2
    private void transfer(){
        if (s2.empty()) {
            while (!s1.empty()) {
                s2.push(s1.pop());
            }
        }
    }

    @Override
    public void enqueue(int x) {
        s1.push(x);
    }

    @Override
    public int dequeue() {
        transfer();
        return s2.pop();
    }

    @Override
    public int peek() {
        transfer();
        return s2.peek();
    }

    @Override
    public boolean empty() {
        return s1.empty() && s2.empty();
    }

    @Override
    public String toString() {
        // collects all elements in s1 from the oldest to the newest
        IntStack temp = new IntArrayStack();
        while (!s1.empty()) {
            temp.push(s1.pop());
        }
        while (!s2.empty()) {
            s1.push(s2.pop());
        }
        while (!temp.empty()) {
            s1.push(temp.pop());
        }
        return s1.toString();
    }

    static void main() {
        IntQueue q = new IntStackQueue();
        System.out.println(q);
    }

}
