import java.util.Scanner;

public class Main {

    static void showMenu() {

        System.out.println("\n=================================================");
        System.out.println("        PRODUCTIVITY INTELLIGENT TASK PLANNER");
        System.out.println("=================================================");
        System.out.println("|                                               |");
        System.out.println("|  1. Add Task                                  |");
        System.out.println("|  2. View Tasks                                |");
        System.out.println("|  3. Search Task                               |");
        System.out.println("|  4. Sort Tasks by Priority                    |");
        System.out.println("|  5. Delete Task                               |");
        System.out.println("|  6. Exit                                      |");
        System.out.println("|                                               |");
        System.out.println("=================================================");
        System.out.print("Enter choice: ");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        TaskLinkedList list = new TaskLinkedList();

        while (true) {

            showMenu();

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.println("\n-----------------------------------------");
                    System.out.println("              ADD NEW TASK               ");
                    System.out.println("-----------------------------------------");

                    System.out.print("Enter Task ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Task Title: ");
                    String title = sc.nextLine();

                    System.out.println("\nPriority Levels:");
                    System.out.println("1 = Low");
                    System.out.println("2 = Medium");
                    System.out.println("3 = High");

                    System.out.print("Enter Priority: ");
                    int priority = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Deadline: ");
                    String deadline = sc.nextLine();

                    list.addTask(id, title, priority, deadline);
                    break;

                case 2:

                    System.out.println("\n-----------------------------------------");
                    System.out.println("                TASK LIST                ");
                    System.out.println("-----------------------------------------");

                    list.displayTasks();
                    break;

                case 3:

                    System.out.println("\n-----------------------------------------");
                    System.out.println("               SEARCH TASK               ");
                    System.out.println("-----------------------------------------");

                    System.out.print("Enter Task ID to search: ");
                    int searchId = sc.nextInt();

                    Task result = SearchTasks.linearSearch(list.head, searchId);

                    if (result != null) {

                        String p;

                        if (result.priority == 3)
                            p = "High";
                        else if (result.priority == 2)
                            p = "Medium";
                        else
                            p = "Low";

                        System.out.println("\nTask Found");
                        System.out.println("----------------------------");
                        System.out.println("ID       : " + result.id);
                        System.out.println("Title    : " + result.title);
                        System.out.println("Priority : " + p);
                        System.out.println("Deadline : " + result.deadline);

                    } else {

                        System.out.println("\n✖ Task Not Found");
                    }

                    break;

                case 4:

                    list.head = SortTasks.mergeSort(list.head);

                    System.out.println("\n✔ Tasks Sorted by Priority");
                    break;

                case 5:

                    System.out.println("\n-----------------------------------------");
                    System.out.println("               DELETE TASK               ");
                    System.out.println("-----------------------------------------");

                    System.out.print("Enter Task ID to delete: ");
                    int deleteId = sc.nextInt();

                    list.deleteTask(deleteId);
                    break;

                case 6:

                    System.out.println("\n=================================");
                    System.out.println("      Exiting Task Planner       ");
                    System.out.println("=================================");

                    System.exit(0);

                default:

                    System.out.println("\nInvalid choice. Try again.");
            }
        }
    }
}