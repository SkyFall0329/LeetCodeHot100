package LinkList;

public class RemoveNthFromEnd_19 {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode Node = new ListNode(0);
        Node.next = head;

        ListNode fast = Node;
        ListNode slow = Node;

        for (int i = 0; i <= n; i++) {
            fast = fast.next;
        }
        while (fast != null) {
            fast = fast.next;
            slow = slow.next;
        }

        slow.next = slow.next.next;
        return Node.next;
    }

    public ListNode removeNthFromEnd1(ListNode head, int n) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode dummy1 = new ListNode(0);
        ListNode reversedHead = reverseList(dummy);
        dummy1.next = reversedHead;
        ListNode curr = dummy1;
        for (int i = 1; i < n && curr.next != null; i++) {
            curr = curr.next;
        }

        if (curr.next != null) {
            curr.next = curr.next.next;
        }

        return reverseList(reversedHead).next;
    }

    private ListNode reverseList(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;

        while (curr != null) {
            ListNode nextTemp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nextTemp;
        }
        return prev;
    }

    public static void main(String[] args) {
        ListNode test = new ListNode(1);
        ListNode test1 = new ListNode(2);
        test.next = test1;
        RemoveNthFromEnd_19 removeNthFromEnd19 = new RemoveNthFromEnd_19();
        removeNthFromEnd19.removeNthFromEnd1(test,1);

    }
}
