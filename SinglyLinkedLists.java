import java.util.Scanner;
/*Jhesyl An T. Cano
*/

public class SinglyLinkedLists {

    //Node Class
    static class Node{
    
        String studentName;
        Node next; //This link to the next students in the list
        
        Node(String studentName){
            this.studentName = studentName;
            this.next = null;
        }
    }
    
    private Node head; //Starting point of the list
    
    //Add a student while keeping the list in an alphabetical order
    public void insertStudent(String Name) {
        if(Name == null || Name.trim().isEmpty()){
            System.out.println("Invalid input. Student name cannot be empty.");
            return;
        }
        
        Node newNode = new Node(Name.trim());
        
        // List is empty OR new name comes before the current head (Have to be alphabetically)
        if(head == null || Name.compareToIgnoreCase(head.studentName)<0){
            newNode.next = head;
            head = newNode;
            System.out.println("Student inserted successfully.");
            return;
        }
        
        //Traverse or visits the list to find the correct alphabetical position
        Node current = head;
        while (current.next != null && Name.compareToIgnoreCase(current.next.studentName) > 0){
            current = current.next;
        }
        
        // Insert the new node between 'current' and 'current.next'
        newNode.next = current.next;
        current.next = newNode;
        
        System.out.println("Student inserted successfully.");
    }
    
    // Remove or delete a student by name
    public void deleteStudent(String Name){
        
        if(head == null){
            System.out.println("Roster is empty. Nothing to delete.");
            return;
        }
        
        if(Name == null || Name.trim().isEmpty()){
            System.out.println("Invalid input.");
            return;
        }
        //If the student to delete is at the head
        if(head.studentName.equalsIgnoreCase(Name.trim())){
        head = head.next;
            System.out.println("Student deleted successfully.");
            return;
        }
        //Search for the student in the rest of the list
        Node current = head;
        while(current.next != null && !current.next.studentName.equalsIgnoreCase(Name.trim())){
            current = current.next;
        }
        // If reached the end without finding the name
        if(current.next == null){
            System.out.println("Student not found.");
            return;
        }
        
        current.next = current.next.next;
        System.out.println("Student deleted successfully.");
    }
    // Prints all names in the list starting from the head
    public void displayRoster(){
        if(head == null){
            System.out.println("Roster is empty.");
            return;
        }
        
        System.out.println("\n Class Roster (Alphabetical Order):");
        System.out.println("--------------------------------------");
        
        Node current = head;
        int count = 1;
        
        while(current != null) {
            System.out.println(count +"."+current.studentName);
            current = current.next; // Move to the next student in the lists
            count++;
        }
    }
    
    public static void main(String[] args){
        
        Scanner scanner = new Scanner(System.in);
        SinglyLinkedLists roster = new SinglyLinkedLists();
        int choice;
        
        do{
            System.out.println("\n===========CLASS ROSTER MENU===========");
            System.out.println("1. Insert Student");
            System.out.println("2. Delete student");
            System.out.println("3. Display Roster");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            
            while(!scanner.hasNextInt()){
                System.out.println("Invalid input. Please enter a number.");
                scanner.next();
                System.out.print("Enter choice: ");
            }
            
            choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice){
            
                case 1:
                    System.out.println("Enter Student Name: ");
                    String nameToInsert = scanner.nextLine();
                    roster.insertStudent((nameToInsert));
                    break;
                    
                case 2:
                    System.out.println("Enter Student Name To Delete: ");
                    String nameToDelete = scanner.nextLine();
                    roster.deleteStudent(nameToDelete);
                    break;
                    
                case 3:
                    roster.displayRoster();
                    break;
                    
                case 4:
                    System.out.println("Exiting program...");
                    break;
                    
                default:
                    System.out.println("Invalid choice. Please select 1-4.");
        }
        } while (choice != 4);
        
        scanner.close();
    }
    
}
 