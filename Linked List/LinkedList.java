public class LinkedList {
    //create a node class
        public class Node{
            //properites(node consists of data and next)
            int data;
            Node next;
            //constructor to initialize the node with data
            public Node(int data){
                this.data=data;
                this.next=null;
            }          
        }
        //unchanageble values
        public static Node head;
        public static Node tail;
        public static int size;
        //add node at first
        public void AddFirst(int data){
            //step-1:create a new node
            Node newNode=new Node(data);
            size++;
            if(head==null){
                head=tail=newNode;
                return;
            }
            //step-2:new node next=head
            newNode.next=head;
            //step-3: head=newnode
            head=newNode;

        }
        //Add node at last
        public void AddLast(int data){
            Node newNode=new Node(data);
            size++;
            if(head==null){
                head=tail=newNode;
                return;
            }
            tail.next=newNode;
            tail=newNode;
        }
        //To print Linked List
        public void Print(){
            Node temp=head;
            if(temp==null){
                System.out.println("Linked list is empty");
                return;
            }
            while(temp!=null){
                System.out.print(temp.data+"->");
                temp=temp.next;
            }
            System.out.println("null");
        }

            public void addmiddle(int idx,int data){
             Node temp=head; 
             int i=0;
              while(i<idx-1) {
               temp=temp.next;
               i++;     
                }
               //i==idx-1 
               Node newNode=new Node(data);
               size++;
               newNode.next=temp.next;
               temp.next=newNode;
              }
              public int removeFirst(){
                int val=head.data;
                if(head==null){
                    System.out.println("LL is empty");
                return -1;
              }
              head=head.next;
              return val;
            }
              public void removeLast(){
                if(tail==null){
                    System.out.println("LL is empty");

                }
                Node temp=head;
                while(temp.next.next!=null){
                    temp=temp.next;
                }
                temp.next=null;
              }

            //iteration search
            public int itrSearch(int key){
                Node temp=head;
                int i=0;
                while(temp!=null){
                    if(temp.data==key){
                        return i;
                    }
                    temp=temp.next;
                    i++;
                }
                return -1;
            }
            //recursive search 
            public int helper(Node head,int key){
                if(head==null){
                    return -1;
                }
                if(head.data==key){
                    return 0;
                }
                int idx=helper(head.next, key);
                if(idx==-1){
                    return-1;
                }
                return idx+1;   
            }
        public int recSearch(int key){
           return helper( head,key);
        }
        //Reverese a Linked list
        public static void reverse(){
            //3 varibales and 4 steps
            Node prev=null;
            Node cur=head;
            Node next;
            while(cur!=null){
                next=cur.next;
                cur.next=prev;
                prev=cur;
                cur=next;
            }
            head=prev;
            
        }
        public static Node Findmiddle(Node head){
            Node sp=head;//slow pointer
            Node fp=head;//fast pointer
            while(fp!=null && fp.next!=null){
                sp=sp.next;//+1
                fp=fp.next.next;//+2
            }
            return sp;
       
        }
        //check palindrome
        public  boolean ispalindrome(){
            if(head==null || head.next==null) return true;
            //step 1->Find middle Node
            Node midnode=Findmiddle(head);

            //step 2->Reverse 2nd half
            Node prev=null;
            Node cur=midnode;
            Node next;
            while(cur!=null){
                next=cur.next;
                cur.next=prev;
                prev=cur;
                cur=next;
            }
            Node right=prev;
            Node left=head;

            //step 3-> Check left half == Right half

            while(right != null){
                if(left.data != right.data){
                    return false;
                }
                right=right.next;
                left=left.next;
            }
            return true;
        }
        public static void main(String[] args) {
            //create a linked list
            LinkedList ll=new LinkedList();
          
            // ll.AddFirst(2); 
            // ll.AddFirst(1);
            // ll.AddLast(3);     
            // ll.AddLast(4);
            // ll.addmiddle(2,5);

            // ll.Print();  
             
            // ll.removeLast();
            // ll.removeFirst();

            // ll.Print();
            // // System.out.println(ll.recSearch(5));
            // // System.out.println(ll.recSearch(20));
            ll.AddFirst(1);
            ll.AddFirst(2);
            ll.AddFirst(2);
            ll.AddFirst(5);
            ll.Print();
            ll.reverse();
            ll.Print();
            System.out.println(ll.ispalindrome());
        }
    }


