package LinkedList.Basic;
class Nodes {
    int data;
    Nodes next;
    Nodes(int data) {
        this.data = data;
        this.next = null;
    }
}
public class TraverselLinkedList {
    public static void traverseList(Nodes head) {
        Nodes current = head;
        while(current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
        System.out.println();
    }
    public static void main(String[] args) {
        // Fixed: Use 'Nodes' to match your class definition
        Nodes head = new Nodes(10);
        head.next = new Nodes(20);
        head.next.next = new Nodes(30);
        head.next.next.next = new Nodes(40);
        System.out.println("Linked List elements : ");
        traverseList(head);
    }
}