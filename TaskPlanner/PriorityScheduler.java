import java.util.PriorityQueue;

class PriorityScheduler {

    PriorityQueue<Task> pq = new PriorityQueue<>(
        (a, b) -> a.priority - b.priority
    );

    void add(Task t) {
        pq.add(t);
    }

    void showNextTask() {

        Task t = pq.peek();

        if (t != null)
            System.out.println("Next Important Task: " + t.title);
    }
}