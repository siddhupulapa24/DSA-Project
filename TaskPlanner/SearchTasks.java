class SearchTasks {

    static Task linearSearch(Task head, int id) {

        Task temp = head;

        while (temp != null) {

            if (temp.id == id) {
                return temp;
            }

            temp = temp.next;
        }

        return null;
    }
}