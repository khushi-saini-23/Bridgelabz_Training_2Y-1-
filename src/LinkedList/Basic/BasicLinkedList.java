package LinkedList.Basic;

public class BasicLinkedList {
    public static void main(String[]args) {
        Node a = new Node(5);
        Node b = new Node(6);
        Node c = new Node(7);
        Node d = new Node(8);
        System.out.println("-----Trick - 2-----");
        a.next = b;
        b.next = c;
        c.next = d;
        System.out.print(a.data+" --> ");
        System.out.print(a.next.data+" --> ");
        System.out.print(a.next.next.data+" --> ");
        System.out.print(a.next.next.next.data+" --> ");
        System.out.println(a.next.next.next.next);
        // BY USING LOOP
        System.out.println();
        System.out.println("---Trick - 3---");
        System.out.println("---Using For Loop---");
   //     Node temp=a;
//        for(int i=0;i<5;i++){
//            if(temp!=null) {
//                System.out.print(temp.data +" --> ");
//                temp = temp.next;
//            }
//        }
        System.out.println("---Using While Loop---");
        Node temp=a;
        while(temp!=null) {
            System.out.print(temp.data + "-->");
            temp= temp.next;
        }
            System.out.println("Null");


    }
}
