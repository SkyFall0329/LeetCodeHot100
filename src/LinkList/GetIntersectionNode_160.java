package LinkList;

public class GetIntersectionNode_160 {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        if (headA == null || headB == null) return null;

        ListNode pA = headA;
        ListNode pB = headB;

        while(pA != pB){
            pA = (pB ==null)? headB: pA.next;
            pB = (pA ==null)? headA: pB.next;
        }
        return pB;
    }
}
