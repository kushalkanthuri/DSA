public class DoubleLL {
    public class Node{
        int data;
        Node next;
        Node prev;
        public Node(int data){
            this.data=data;
            this.next=null;
            this.prev=null;
        }
    }
    public static Node head;
    public static Node tail;
    public static int size;
    //add
    public void addFirst(int data){
        Node newnode=new Node(data);
        size++;
        if(head==null){
            head=tail=newnode;
            return;
        }

        newnode.next=head;
        head.prev=newnode;
        head=newnode;
    }
    //remove first
    public void removeFirst(){
        if(head==null){
            return ;
        }
        if(size==1){
            head=tail=null;
            return;

        }
       head=head.next;
       head.prev=null;
       size--;
    }
    //add last
    public void addLast(int data){
        //find last node
        Node newnode = new Node(data);
        if(head == null) {
         head = tail = newnode;
      } 
        tail.next = newnode;
        newnode.prev = tail;
        tail = newnode;
    }
    //remove last
    public void removeLast(){
        if(head==null){
            head=tail=null;
            return;
        }
        tail=tail.prev;
        tail.next=null;
        
    }
    //reverse
    public void reverse(){
        Node cur=head;
        Node prev=null;
        Node next;
        while(cur!=null){
            next=cur.next;
            cur.next=prev;

            //same as single LL but one extra line
            cur.prev=next;

            prev=cur;
            cur=next;
        }
        head=prev;
    }
    //print
    public void print(){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+"<->");
            temp=temp.next;
        }
        System.out.println("null");
    }
    public static void main(String[] args) {
        DoubleLL dll=new DoubleLL();
        dll.addFirst(5);
        dll.addFirst(4);
        dll.addFirst(3);
        dll.addFirst(2);
        dll.addFirst(1);
        dll.print();
        dll.reverse();
        dll.print();


    }
}
