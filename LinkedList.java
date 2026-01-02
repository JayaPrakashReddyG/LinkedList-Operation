import java.util.*;
class Node {
    int data;
    Node next;
    Node(int data) {
        this.data=data;
        this.next=null;
    }
}
public class LinkedList {
    static Node head=null;
    static void addFirst(int data) {
        Node newNode=new Node(data);
        newNode.next=head;
        head=newNode;
    }
    static void addLast(int data) {
        Node newNode=new Node(data);
        if (head==null) {
            head=newNode;
            return;
        }
        Node temp=head;
        while (temp.next!=null) {
            temp=temp.next;
        }
        temp.next=newNode;
    }
    static void mydisplay() {
        Node temp=head;
        while (temp!=null) {
            System.out.print(temp.data+ "->");
            temp=temp.next;
        }
    }
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        do{
        System.out.println("1. InsertAt First");
        System.out.println("2. InsertAt Last");
        System.out.println("3. display");
        System.out.print("Enter your choice:");
        int opr=sc.nextInt();
        switch(opr){
            case 1->{
                System.out.print("Enter value:");
                int val=sc.nextInt();
                addFirst(val);
            }
            case 2->{
                System.out.print("Enter value:");
                int val=sc.nextInt();
                addLast(val);
            }
            case 3->{
                mydisplay();
            }
            default -> {
                System.out.println("invalid choice");
                System.out.println("the executed...successfully...");
            }
        }
        }while(true);
    }
}
