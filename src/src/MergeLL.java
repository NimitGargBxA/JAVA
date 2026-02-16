public class MergeLL {
    public static ListNode merge(ListNode l1, ListNode l2){
        ListNode dummy = new ListNode(0);
        ListNode head = dummy;
        while(l1 != null || l2 != null){
            if(l1 == null){
                dummy.next = l2;
                l2 = l2.next;
            } else if (l2 == null){
                dummy.next = l1;
                l1 = l1.next;
            } else {
                if(l1.value < l2.value){
                    dummy.next = l1;
                    l1 = l1.next;
                } else {
                    dummy.next = l2;
                    l2 = l2.next;
                }
            }
            dummy = dummy.next;
        }
        return head.next;
    }

    public static void print(ListNode head){
        while(head != null){
            System.out.print(head.value + " ");
            head = head.next;
        }
        System.out.println();
    }

    public static ListNode remove(ListNode head) {
        if (head == null) return null;

        ListNode current = head;
        while (current.next != null) {
            if (current.value == current.next.value) {
                current.next = current.next.next;
            } else {
                current = current.next;
            }
        }
        return head;
    }


    public static void main(String[] args) {
        ListNode l1 = new ListNode(1);
        ListNode l2 = new ListNode(4);
        ListNode l3 = new ListNode(6);
        ListNode l7 = new ListNode(10);
        l1.next = l2;
        l2.next = l3;
        l3.next = l7;

        ListNode l4 = new ListNode(1);
        ListNode l5 = new ListNode(3);
        ListNode l6 = new ListNode(6);
        l4.next = l5;
        l5.next = l6;

        ListNode merged = merge(l1, l4);
        ListNode removedDuplicates = remove(merged);
        print(removedDuplicates);
    }
}
