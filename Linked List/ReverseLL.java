import java.util.*;
public class ReverseLL {
    class Node{
        int data;
        Node next;
      public void Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    public static void main(String[] args) {
        LinkedList ll=new LinkedList();
        ll.AddFirst(1);
        ll.AddFirst(2);
        ll.AddFirst(3);
        ll.Print();
    
    }
}
