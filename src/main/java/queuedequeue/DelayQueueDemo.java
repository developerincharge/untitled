package queuedequeue;

import java.util.concurrent.*;

public class DelayQueueDemo {
    public static void main(String[] args) {
        System.out.println("DelayQueue Demo");

        // Thread-safe unbounded blocking queue of delayed elements
        // Elements can only be taken from queue when their delay has expired
        // Useful for scheduling tasks to be executed after a certain delay
        // Internally it uses a priority queue to order elements based on their delay time
        BlockingQueue<DelayedTask> delayQueue = new DelayQueue<>();
        try {
            delayQueue.put(new DelayedTask("Task1", 1000)); // 3 seconds delay
            delayQueue.put(new DelayedTask("Task2", 4000)); // 1 second delay
            delayQueue.put(new DelayedTask("Task3", 2000)); // 2
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
       while (!delayQueue.isEmpty()) {
            try {
                DelayedTask task = delayQueue.take(); // Blocks until the delay has expired
                System.out.println("Executed: " + task.getTaskName() + " after " +
                        (System.currentTimeMillis() - task.getStartTime()) + " ms");
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

    }
}

class DelayedTask implements Delayed {
    private final String taskName;
    private final long delayTime; // in milliseconds
    private final long startTime;

    public DelayedTask(String taskName, long delayTime) {
        this.taskName = taskName;
        this.delayTime = delayTime;
        this.startTime = System.currentTimeMillis();
    }

    @Override
    public long getDelay(TimeUnit unit) {
        long diff = (startTime + delayTime) - System.currentTimeMillis();
        return unit.convert(diff, TimeUnit.MILLISECONDS);
    }

    @Override
    public int compareTo(Delayed o) {
        if (this.getDelay(TimeUnit.MILLISECONDS) < o.getDelay(TimeUnit.MILLISECONDS)) {
            return -1;
        }
        if (this.getDelay(TimeUnit.MILLISECONDS) > o.getDelay(TimeUnit.MILLISECONDS)) {
            return 1;
        }
        return 0;
    }

    @Override
    public String toString() {
        return this.taskName;
    }

    public String getTaskName() {
        return taskName;
    }

    public long getDelayTime() {
        return delayTime;
    }

    public long getStartTime() {
        return startTime;
    }
}
