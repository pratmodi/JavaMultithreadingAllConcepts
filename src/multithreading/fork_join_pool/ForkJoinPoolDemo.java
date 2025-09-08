package multithreading.fork_join_pool;

import java.util.concurrent.RecursiveTask;
import java.util.concurrent.ForkJoinPool;

class SumTask extends RecursiveTask<Long> {
    private final long start;
    private final long end;
    private final long threshold = 10_000;

    public SumTask(long start, long end) {
        this.start = start;
        this.end = end;
    }

    @Override
    protected Long compute() {
        long length = end - start + 1;
        if (length <= threshold) {
            long sum = 0;
            for (long i = start; i <= end; i++) {
                sum += i;
            }
            return sum;
        } else {
            long mid = start + length / 2;
            SumTask leftTask = new SumTask(start, mid - 1);
            SumTask rightTask = new SumTask(mid, end);

            leftTask.fork(); // Fork left task asynchronously
            long rightResult = rightTask.compute(); // Compute right task synchronously
            long leftResult = leftTask.join(); // Wait and get left task result

            return leftResult + rightResult;
        }
    }
}

public class ForkJoinPoolDemo {
    public static void main(String[] args) {
        ForkJoinPool pool = new ForkJoinPool();

        long start = 1;
        long end = 100_000;

        SumTask task = new SumTask(start, end);

        long result = pool.invoke(task);

        System.out.println("Sum from " + start + " to " + end + " is " + result);
    }
}
