import java.util.LinkedList;
import java.util.Queue;

/*
 * Small producer-consumer demonstration.
 * wait() releases the monitor; notifyAll() wakes waiting threads.
 */
public class ReportQueue {
    private final Queue<String> queue = new LinkedList<>();
    private boolean finished = false;

    public synchronized void produce(String report) {
        queue.offer(report);
        notifyAll();
    }

    public synchronized String consume() throws InterruptedException {
        while (queue.isEmpty() && !finished) wait();
        return queue.poll();
    }

    public synchronized void finish() {
        finished = true;
        notifyAll();
    }
}
