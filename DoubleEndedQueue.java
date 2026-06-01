//Double Ended Queue
import java.util.Scanner;

class Deque {
    private class Node {
        
        int data;
        Node next; //This is the pointer to the next node (towards the rear)
        Node previous; //This is the pointer to the previous node (towards front)
        
        Node(int data){
            this.data = data;
        }
    }
    
    private Node head; //Here, it tracks the front of the Double Ended Queue
    private Node tail; //Here, it tracks the rear of the Double Ended Queue
    private int size; //And this tracks the number of elements for validation(how many element are there in the list)
    
    public Deque(){
        this.head = null;
        this.tail = null;
        this.size = 0;
    }
    /** Create a new node. If the list is empty, then the new node/element you inserted becomes both head and tail.
     * Otherwise, you link it to the current head and update the head pointer.
     */
    
    public void enqueueFront(int data){
        Node newNode = new Node(data);
        if (isEmpty()){
            head = tail =newNode;
        }else{
            newNode.next = head;
            head.previous = newNode;
            head = newNode;
        }
        size++;
        System.out.println("Successfully added " +data+ " to the front.");
    }
    /** Link the new node to the current tail. 
     * The old tail's next becomes the new node, and the new node's previous points to the old tail.
     */
    
    public void enqueueRear(int data){
        Node newNode = new Node(data);
        if(isEmpty ()){
            head = tail = newNode;
        }else{
            newNode.previous = tail;
            tail.next = newNode;
            tail = newNode;
        }
        size++;
        System.out.println("Successfully added "+data+" to the rear.");
    }
    /** Check if empty to prevent NullPointerExceptions.
     * Shift head to the next node and break the link to the old head.
     */
    
    public int dequeueFront(){
        if (isEmpty ()) throw new IllegalStateException("Cannot dequeue: Deque is empty.");
        int data = head.data;
        head = head.next;
        
        if(head == null){
            tail = null; //The list is now empty
        }else{
            head.previous = null; //Remove reference to deleted node
        }
        size--;
        return data;
    }
    /** Shift the tail to the previous node.
     * If the new tail is null, the list is empty, so head must also be null.
     */
    
    public int dequeueRear(){
        if (isEmpty ()) throw new IllegalStateException("Cannot dequeue: Deque is empty.");
        int data =tail.data;
        tail = tail.previous;
        
        if(tail == null){
            head = null;
        }else{
            tail.next = null;
        }
        size--;
        return data;
    }
    
    public int peekFront(){
        if (isEmpty ()) throw new IllegalStateException("Deque is empty.");
        return head.data;
    }
    
    public int peekRear(){
        if (isEmpty ()) throw new IllegalStateException("Deque is empty.");
        return tail.data;
    }
    public boolean isEmpty(){
        return head == null;
    }
    
    /**Display method which traverses the lists from head/front to tail/rear to show current state.
     */
    
    public void display(){
        if(isEmpty()){
            System.out.println("\n[Deque State: EMPTY ]");
            return;
        }
        Node current = head;
        System.out.print("\n[ Deque State: ");
        while (current != null){
            System.out.print(current.data+(current.next != null ? " <-> " :" "));
            current = current.next;
        }
        System.out.println(" ] (Size: " + size + ")");
    }
}

public class DoubleEndedQueue {

    public static void main(String[] args) {
        Deque myDeque = new Deque();
        Scanner sc = new Scanner(System.in);
        int choice = 0;
        
        System.out.println("=============================================");
        System.out.println("        DOUBLE ENEDED QUEUE ACTIVITY         ");
        System.out.println("=============================================");
        
        while (choice != 7){
            System.out.println("\nOPERATIONS:");
            System.out.println("1. Enqueue Front    2. Enqueue Rear     3.Dequeue Front");
            System.out.println("4. Dequeue Rear     5. Peek Front       6. Peek Rear");
            System.out.println("7. Exit Program");
            System.out.print("Select an option: ");
            
            //Basic input validation to prevent crashes or error if user input a non-integer input
            if(!sc.hasNextInt()){
                System.out.println("Invalid input. Please enter a number 1-7");
                sc.next();
                continue;
            }
            choice = sc.nextInt();
            
            try {
                switch (choice){
                    case 1:
                        System.out.print("Enter value: ");
                        myDeque.enqueueFront(sc.nextInt());
                        break;
                    case 2:
                        System.out.print("Enter value: ");
                        myDeque.enqueueRear(sc.nextInt());
                        break;
                    case 3:
                        System.out.print("Dequeued: "+ myDeque.dequeueFront());
                        break;
                    case 4:
                        System.out.print("Dequeued: "+ myDeque.dequeueRear());
                        break;
                    case 5:
                        System.out.print("Front: "+myDeque.peekFront());
                        break;
                    case 6:
                        System.out.print("Front: "+myDeque.peekRear());
                        break;
                    case 7:
                        System.out.print("Exiting...");
                        break;
                    default:
                        System.out.print("Invalid choice. Try again.");
                }
            }catch (Exception e){
                //Handles boundary conditions (Empty Deque errors)
                System.out.println("ERROR: "+e.getMessage());
            }
            
            if (choice != 7) myDeque.display();
        }
        sc.close();
    }
    
}
