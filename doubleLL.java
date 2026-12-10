
class Node{
  int data;
  Node prev;
  Node next;

    public Node(int newdata) {
      this.data = newdata;
      this.prev = null;
      this.next = null;
    }
}

public class doubleLL {

  public static Node insertAtfirst(Node head, int newdata){
    
    Node newNode = new Node(newdata);

    newNode.next = head;
    if(head != null){
      head.prev = newNode;
    }
    newNode.prev = null;
    return  newNode;
  }
  
  public static void printList(Node head){
    Node temp = head;
    while(temp != null){
      System.out.print(temp.data);
      if(temp.next != null){
        System.out.print("<-->");
      }
      temp  = temp.next;
    }
    System.out.println();
  }
  public static Node insertAtend(Node head, int newdata){
    Node newNode = new Node(newdata);
    
    Node temp = head;

    if(head == null){
      return newNode;
    }else{
      while(temp.next != null){
        temp = temp.next;
      }
    }
    temp.next = newNode;
    newNode.prev = temp;

    return  head;

  }
  public static void main(String[] args) {
    
    Node head = new Node(10);
    head.next = new Node(20);
    head.next.next = new Node(30);
    head.next.next.next = new Node(40);
    head.next.next.next.next = new Node(50);

    int newdata = 200;
    head = insertAtend(head, newdata);
    printList(head);
  }
}
