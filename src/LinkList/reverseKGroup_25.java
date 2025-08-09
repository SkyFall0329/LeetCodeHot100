package LinkList;

public class reverseKGroup_25 {
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode dummy = new ListNode(0);
        dummy.next =head;
        ListNode fast = dummy.next;
        ListNode slow = dummy.next;
        while(fast.next!=null){
            for(int i=0;i<k;i++){
                fast = fast.next;
                if(fast.next == null){
                    break;
                }
            }
            int temp = fast.data;
            fast.data = slow.data;
            slow.data = temp;
            fast = fast.next;
            slow = fast;
        }
        return dummy.next;
    }
}
