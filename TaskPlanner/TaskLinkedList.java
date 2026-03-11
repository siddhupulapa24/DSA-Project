class TaskLinkedList {

    Task head;

    // Check duplicate task
    boolean taskExists(int id, String title) {

        Task temp = head;

        while (temp != null) {

            if (temp.id == id || temp.title.equalsIgnoreCase(title)) {
                return true;
            }

            temp = temp.next;
        }

        return false;
    }

    // Add task
    void addTask(int id, String title, int priority, String deadline) {

        if (taskExists(id, title)) {

            System.out.println("\n✖ Error: Task with same ID or Title already exists!");
            return;
        }

        Task newTask = new Task(id, title, priority, deadline);

        if (head == null) {

            head = newTask;
            System.out.println("\n✔ Task Added Successfully!");
            return;
        }

        Task temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newTask;

        System.out.println("\n✔ Task Added Successfully!");
    }

    // Display tasks
    void displayTasks() {

        if (head == null) {

            System.out.println("\nNo tasks available.");
            return;
        }

        Task temp = head;

        System.out.println("-------------------------------------------------------------");
        System.out.printf("%-10s %-20s %-10s %-15s\n",
                "ID", "TITLE", "PRIORITY", "DEADLINE");
        System.out.println("-------------------------------------------------------------");

        while (temp != null) {

            String p;

            if (temp.priority == 3)
                p = "High";
            else if (temp.priority == 2)
                p = "Medium";
            else
                p = "Low";

            System.out.printf("%-10d %-20s %-10s %-15s\n",
                    temp.id,
                    temp.title,
                    p,
                    temp.deadline);

            temp = temp.next;
        }

        System.out.println("-------------------------------------------------------------");
    }

    // Delete task
    void deleteTask(int id) {

        if (head == null) {

            System.out.println("\nNo tasks available.");
            return;
        }

        if (head.id == id) {

            head = head.next;
            System.out.println("\n✔ Task Deleted Successfully!");
            return;
        }

        Task temp = head;
        Task prev = null;

        while (temp != null && temp.id != id) {

            prev = temp;
            temp = temp.next;
        }

        if (temp == null) {

            System.out.println("\n✖ Task not found.");
            return;
        }

        prev.next = temp.next;

        System.out.println("\n✔ Task Deleted Successfully!");
    }
}