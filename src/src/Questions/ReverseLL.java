package Questions;

class Node {
    int val;
    Node next;

    Node(int val){
        this.val = val;
        this.next = null;
    }
}

public class ReverseLL {
    public static Node reverse(Node head){
        Node prev = new Node(-1);
        Node curr = head;

        while(curr != null){
            Node nex = curr.next; 
            curr.next = prev;
            prev = curr;
            curr = nex;           
        }

        return prev;
    }

    public static void main(String[] args) {
       Node n1 = new Node(1);
       Node n2 = new Node(2);
       Node n3 = new Node(3);
       Node n4 = new Node(4);
       Node n5 = new Node(5);
       Node n6 = new Node(6);
       Node n7 = new Node(7);

       n1.next = n2;
       n2.next = n3;

       n4.next = n5;
       n5.next = n6;
       n6.next = n7;
      
       n1 = reverse(n1);
       n4 = reverse(n4);
    }
}
