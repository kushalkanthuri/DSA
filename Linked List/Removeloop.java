import java.lang.classfile.components.ClassPrinter.ListNode;
import java.util.LinkedList;

public class Removeloop {
    public static void main(String[] args) {
        ListNode head = new ListNode(10);
        ListNode second = new ListNode(20);
        ListNode third = new ListNode(30);
        ListNode fourth = new ListNode(40);

        // Link nodes
        head.next = second;
        second.next = third;
        third.next = fourth;

        // Create a loop (link last node to the second node)
        fourth.next = second;

        // Print the LinkedList
        System.out.println(head);

        
    }
}
