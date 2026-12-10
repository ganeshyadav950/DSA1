import java.util.ArrayList;

class  Node {
  int data;
  Node next;

  Node(int newdata){
    data = newdata;
    next = null;
  }
}
public class basic {

  public static void traverseItrativ(Node head){
    while(head != null){
      System.out.print(head.data);
      if(head.next != null) System.out.print("-->");


      head = head.next;
    }
    System.out.println();
  }

  public static void traverseRecursive(Node head){
    if(head == null){
      System.out.println();
      return;
    }
    System.out.print(head.data);

    if(head.next != null){
      System.out.print("-->");
    }
    traverseRecursive(head.next);
  }
  // insert at end 
  public static Node insertAtend(Node head, int endVal){
    Node newNode =  new Node(endVal);
    if(head == null){
      return newNode;
    }
    Node temp =  head;
    while(temp.next != null){
      temp = temp.next;

    }
    temp.next = newNode;

    return head;

  }
  public static void printList(Node head)
  {
    while(head != null){
      System.out.print(head.data);
      if(head.next != null){
        System.out.print("-->");
      
      }
        head = head.next;
    }
    System.out.println();
  }
  //insertion at any place 
  public static Node insertAtany(Node head, int pos, int val){
    if(pos < 1) return head;

    if(pos  == 1){
      Node newnode =  new Node(val);
      newnode.next = head;
      return head;

    }
    Node curr = head;
    for(int i = 1 ; i<pos-1 &&  curr != null ; i++){
      curr = curr.next;
    }
    if(curr == null){
      return head;
    }
    Node node = new Node(val);

    node.next = curr.next;
    curr.next = node;

    return head;

  }
  public static Node removeAtAny(Node head, int pos){
    ArrayList<Node> store = new ArrayList<>();
    
    Node temp =  head;
    while(temp != null){
      store.add(temp);
      temp = temp.next;
    }
    if(pos == 1){
     Node curr = head;
      head = head.next;
      curr = null;
      return head;
    }

    Node prev = store.get(pos-2);
    Node delNode = store.get(pos-1);

    prev.next = delNode.next;
    delNode = null;

    return head;
  }

  public static Node removeAtAny1(Node head , int pos){
    Node temp = head;
    if(head.next == null){
      return  head;
    }
    if(pos == 1){
      Node curr = head;
      head = head.next;
      curr = null;
      return head;
    }
    Node prev = null;
    for(int i=1; i<pos; i++){
      prev = temp;
      temp = temp.next;
    }
    prev.next = temp.next;
    temp = null;
    return  head;
  }

  public static void main(String[] args) {
    Node head = new Node(10);
    head.next = new Node(20);
     head.next.next = new Node(30);
    head.next.next.next = new Node(40);
    head.next.next.next.next = new Node(50);
    // traverseRecursive(head);

    // traverseItrativ(head);
  //   int endVal = 60;
  //   head = insertAtend(head, endVal);
  //  printList(head);
  //  int pos = 4;
  //  int val = 0;
  //  head = insertAtany(head, pos, val);
  //  printList(head);

  int pos = 4;
  head =  removeAtAny1(head, pos);
  printList(head);
    
  }
  
}
