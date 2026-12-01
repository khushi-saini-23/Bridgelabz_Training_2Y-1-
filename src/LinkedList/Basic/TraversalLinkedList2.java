package LinkedList.Basic;

public class TraversalLinkedList2 {
    public static class Node{
        int data;
        Node next;
        public Node(int data){
            this.data=data;
        }
    }

    // INSERT DATA AT END

    public static Node head;
    public static Node tail;
    public static void insertAtEnd(int value){
        Node temp= new Node(value);
        if(head==null){
            head = temp;
            tail=temp;
        }else{
            tail.next=temp;
            tail=temp;
        }
    }

    // INSERT DATA AT START

    public static void insertAtStart(int value){
        Node temp=new Node(value);
        if(head==null){
            head=temp;
            tail=temp;
        }else{
            head.next=temp;
            head=temp;
        }
    }

    // FOR COUNT NUMBER OF NODE.

    public static void  countNodes(){
        Node temp=head;
        int count=0;
        while(temp!=null){
            count++;
            temp=temp.next;
        }
        System.out.println();
        System.out.print("Count :- "+count);

    }

    // TO DISPLAY LINKED LIST

    public static void Display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " --> ");
            temp = temp.next;
        }
    }
    public static Node findMid(Node head) {
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }

        public static void main(String[]args){
            insertAtEnd(10);
            insertAtEnd(20);
            insertAtEnd(30);
            insertAtEnd(40);
            insertAtEnd(50);

            Display();
            countNodes();
            Node mid = findMid(head);
            System.out.println("\nMiddle Element: " + mid.data);
        }
    }


