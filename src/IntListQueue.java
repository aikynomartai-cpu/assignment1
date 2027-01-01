public class IntListQueue implements IntQueue{
    private IntList queue;

    IntListQueue(){
        queue = new IntList();
    }

    @Override
    public void enqueue(int x) {
        queue.addLast(x);
    }

    @Override
    public int dequeue() {
        return queue.removeFirst();
    }

    @Override
    public int peek() {
        return queue.get(0);
    }

    @Override
    public boolean empty() {
        return queue.isEmpty();
    }

    @Override
    public String toString() {
        return queue.toString();
    }

    static void main() {
        IntListQueue q = new IntListQueue();
        System.out.println(q);
    }
}
