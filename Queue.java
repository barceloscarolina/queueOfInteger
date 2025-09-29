public class Queue {

    private LinkedListOfInteger queue;

    public Queue() {
        queue = new LinkedListOfInteger();
    }

    public void enqueue(Integer element) {

        queue.add(element);

    }

    public Integer dequeue() {

        if (isEmpty())
            throw new EmptyQueueException("Empty Queue!");

        return queue.removeByIndex(0);

    }

    public Integer head() {
        if (isEmpty())
            throw new EmptyQueueException("Empty Queue!");

        return queue.get(0);
    }

    public Integer size() {
        return queue.size();
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }

    public void clear() {
        queue.clear();
    }

}