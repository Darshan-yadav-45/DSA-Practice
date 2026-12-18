
package Java;

public class AddTwoNumbers {

    // Definition of Linked List Node
    static class ListNode {
        int val;
        ListNode next;

        ListNode() {}

        ListNode(int val) {
            this.val = val;
        }

        ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }

    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {

        ListNode dummy = new ListNode(0);
        ListNode current = dummy;

        int carry = 0;

        while (l1 != null || l2 != null || carry != 0) {

            int sum = carry;

            if (l1 != null) {
                sum += l1.val;
                l1 = l1.next;
            }

            if (l2 != null) {
                sum += l2.val;
                l2 = l2.next;
            }

            carry = sum / 10;

            current.next = new ListNode(sum % 10);
            current = current.next;
        }

        return dummy.next;
    }

    // Display linked list
    public static void printList(ListNode node) {

        while (node != null) {
            System.out.print(node.val);

            if (node.next != null) {
                System.out.print(" -> ");
            }

            node = node.next;
        }

        System.out.println();
    }

    public static void main(String[] args) {

        AddTwoNumbers obj = new AddTwoNumbers();

        // First number: 342 (stored as 2 -> 4 -> 3)
        ListNode l1 = new ListNode(2,
                new ListNode(4,
                new ListNode(3)));

        // Second number: 465 (stored as 5 -> 6 -> 4)
        ListNode l2 = new ListNode(5,
                new ListNode(6,
                new ListNode(4)));

        ListNode result = obj.addTwoNumbers(l1, l2);

        printList(result);
    }
}
