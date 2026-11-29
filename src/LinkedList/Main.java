package LinkedList;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Solution solution = new Solution();

        // --- Пункты 4 и 5: воспроизведение Example 1, 2 и 3 с помощью своего ListNode ---

        // Example 1: list1 = [1, 2, 4], list2 = [1, 3, 4] -> [1, 1, 2, 3, 4, 4]
        ListNode ex1List1 = new ListNode(1, new ListNode(2, new ListNode(4)));
        ListNode ex1List2 = new ListNode(1, new ListNode(3, new ListNode(4)));
        ListNode res1 = solution.mergeTwoLists(ex1List1, ex1List2);
        System.out.print("Example 1: ");
        printList(res1);

        // Example 2: list1 = [], list2 = [] -> []
        ListNode ex2List1 = null;
        ListNode ex2List2 = null;
        ListNode res2 = solution.mergeTwoLists(ex2List1, ex2List2);
        System.out.print("Example 2: ");
        printList(res2);

        // Example 3: list1 = [], list2 = [0] -> [0]
        ListNode ex3List1 = null;
        ListNode ex3List2 = new ListNode(0);
        ListNode res3 = solution.mergeTwoLists(ex3List1, ex3List2);
        System.out.print("Example 3: ");
        printList(res3);

        // --- Пункт 7: решение с помощью стандартного LinkedList и класса Collections ---
        LinkedList<Integer> stdList1 = new LinkedList<>(List.of(1, 2, 4));
        LinkedList<Integer> stdList2 = new LinkedList<>(List.of(1, 3, 4));

        LinkedList<Integer> mergedStdList = new LinkedList<>(stdList1);
        mergedStdList.addAll(stdList2);
        Collections.sort(mergedStdList);

        System.out.println("Через стандартный LinkedList и Collections: " + mergedStdList);
    }

    // Вспомогательный метод для красивого вывода кастомного ListNode
    private static void printList(ListNode head) {
        System.out.print("[");
        while (head != null) {
            System.out.print(head.val);
            if (head.next != null) {
                System.out.print(", ");
            }
            head = head.next;
        }
        System.out.println("]");
    }
}
