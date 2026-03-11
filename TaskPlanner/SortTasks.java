class SortTasks {

    static Task mergeSort(Task head) {

        if (head == null || head.next == null)
            return head;

        Task middle = getMiddle(head);
        Task next = middle.next;

        middle.next = null;

        Task left = mergeSort(head);
        Task right = mergeSort(next);

        return merge(left, right);
    }

    static Task merge(Task a, Task b) {

        if (a == null) return b;
        if (b == null) return a;

        Task result;

        if (a.priority >= b.priority) {

            result = a;
            result.next = merge(a.next, b);

        } else {

            result = b;
            result.next = merge(a, b.next);
        }

        return result;
    }

    static Task getMiddle(Task head) {

        if (head == null)
            return head;

        Task slow = head;
        Task fast = head.next;

        while (fast != null) {

            fast = fast.next;

            if (fast != null) {

                slow = slow.next;
                fast = fast.next;
            }
        }

        return slow;
    }
}