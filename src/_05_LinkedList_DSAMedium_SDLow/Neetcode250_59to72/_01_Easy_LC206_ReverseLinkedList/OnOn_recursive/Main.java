package _05_LinkedList_DSAMedium_SDLow.Neetcode250_59to72._01_Easy_LC206_ReverseLinkedList.OnOn_recursive;

public class Main {
    public static ListNode reverseList(ListNode head) {
        if (head.next == null) { // *** here we should use head == null || head.next == null to handle empty list, for simplicity I ignored this condition ***
            return head;
        }
        ListNode newHead = reverseList(head.next);
        // Reverse the current connection.
        // Example: if head = 3, make node 4 point to node 3 (4 -> 3).
        head.next.next = head;
        // Break the original forward connection.
        // Example: make node 3 point to null (3 -> null).
        head.next = null;
        // Return the new head of the reversed linked list.
        // In this example, node 4 is the new head.
        return newHead;
    }
/*
GOING DOWN
──────────
reverseList(1)
    reverseList(2)
        reverseList(3)
            reverseList(4)
                BASE CASE
                return 4

COMING BACK
───────────
            head = 3
            4.next = 3
            3.next = null
            return 4

        head = 2
        3.next = 2
        2.next = null
        return 4

    head = 1
    2.next = 1
    1.next = null
    return 4
 */

    public static void printList(ListNode head) {
        while (head != null) {
            System.out.print(head.val + " -> ");
            head = head.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);
        System.out.println("Original List:");
        printList(head);
        ListNode reversedHead = reverseList(head);
        System.out.println("Reversed List:");
        printList(reversedHead);
    }
}