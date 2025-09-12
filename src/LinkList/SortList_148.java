package LinkList;

public class SortList_148 {
    public ListNode sortList(ListNode head) {
        if (head == null || head.next == null) {
            return head; // 递归终止
        }

        // 1. 找中点
        ListNode mid = getMid(head);
        ListNode rightHead = mid.next;
        mid.next = null; // 断开链表

        // 2. 递归左右排序
        ListNode left = sortList(head);
        ListNode right = sortList(rightHead);

        // 3. 合并
        return merge(left, right);
    }

    // 快慢指针找中点
    private ListNode getMid(ListNode head) {
        ListNode slow = head, fast = head.next;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    // 合并两个有序链表
    private ListNode merge(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0);
        ListNode p = dummy;

        while (l1 != null && l2 != null) {
            if (l1.data < l2.data) {
                p.next = l1;
                l1 = l1.next;
            } else {
                p.next = l2;
                l2 = l2.next;
            }
            p = p.next;
        }
        p.next = (l1 != null) ? l1 : l2;
        return dummy.next;
    }
}
