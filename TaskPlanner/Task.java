class Task {

    int id;
    String title;
    int priority;
    String deadline;
    Task next;

    Task(int id, String title, int priority, String deadline) {

        this.id = id;
        this.title = title;
        this.priority = priority;
        this.deadline = deadline;
        this.next = null;
    }
}