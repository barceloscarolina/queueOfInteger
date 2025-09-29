public class EmptyQueueExpection extends RuntimeException {

    public EmptyQueueExpection(String message) {
        super(message);
    }

    public EmptyQueueExpection() {

    }

}
