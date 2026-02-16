class ListNode {
    int value;
    ListNode next;

    ListNode(int value) {
        this.value = value;
        this.next = null;
    }
}

public class Practice7 {
    public static ListNode merge(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0);
        ListNode head = dummy;
        while (l1 != null || l2 != null) {
            if (l1 == null) {
                dummy.next = l2;
                l2 = l2.next;
            } else if (l2 == null) {
                dummy.next = l1;
                l1 = l1.next;
            } else {
                if (l1.value < l2.value) {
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

    public static void print(ListNode head) {
        while (head != null) {
            System.out.print(head.value + " ");
            head = head.next;
        }
        System.out.println();
    }

    public static int createNumber(ListNode head) {
        int ans = 0;
        while (head != null) {
            ans += head.value;
            ans *= 10;
            head = head.next;
        }
        return ans;
    }

    public static void main(String[] args) {
        ListNode l1 = new ListNode(2);
        ListNode l2 = new ListNode(4);
        ListNode l3 = new ListNode(6);
        ListNode l7 = new ListNode(10);
        l1.next = l2;
        l2.next = l3;
        l3.next = l7;

        ListNode l4 = new ListNode(1);
        ListNode l5 = new ListNode(3);
        ListNode l6 = new ListNode(5);
        l4.next = l5;
        l5.next = l6;

        // ListNode merged = merge(l1, l4);
        // print(merged);

        int num1 = createNumber(l1);
        int num2 = createNumber(l4);

        System.out.println(num1 + " " + num2);

        int ans = num1 * num2;
        ListNode newHead = new ListNode(-1);
        ListNode dummy = newHead;
        while (ans > 0) {
            ListNode newNode = new ListNode(ans % 10);
            ans = ans / 10;
            newHead.next = newNode;
            newHead = newHead.next;
        }
        while (dummy != null) {
            System.out.println(dummy.value);
            dummy = dummy.next;
        }
    }
}
