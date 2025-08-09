package LinkList;

// 定义节点类
class ListNode {
    int data;       // 节点存储的数据
    ListNode next;      // 指向下一个节点

    public ListNode(int data) {
        this.data = data;
        this.next = null;
    }
}

// 定义链表类
public class LinkedListDemo {
    private ListNode head;

    // 在链表末尾添加新节点
    public void add(int data) {
        ListNode newListNode = new ListNode(data);
        if (head == null) {
            head = newListNode;  // 第一个节点
        } else {
            ListNode current = head;
            while (current.next != null) { // 找到最后一个节点
                current = current.next;
            }
            current.next = newListNode;
        }
    }

    // 打印链表
    public void printList() {
        ListNode current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

    // 删除指定值的节点（只删第一个匹配的）
    public void delete(int data) {
        if (head == null) return;

        if (head.data == data) {
            head = head.next; // 删除头结点
            return;
        }

        ListNode current = head;
        while (current.next != null && current.next.data != data) {
            current = current.next;
        }

        if (current.next != null) {
            current.next = current.next.next; // 跳过要删除的节点
        }
    }

    // 主函数示例
    public static void main(String[] args) {
        LinkedListDemo list = new LinkedListDemo();
        list.add(10);
        list.add(20);
        list.add(30);
        list.printList();  // 输出：10 -> 20 -> 30 -> null

        list.delete(20);
        list.printList();  // 输出：10 -> 30 -> null
    }
}
