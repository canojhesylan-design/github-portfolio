package linkedlist;


    class Node{ //Stores the data
        int data;
        Node next;
        
        //constructor sa node, mu run if mag type tag new data
        public Node(int data) {
            this.data = data; //ga set ug value
            this.next = null; 
        }
    }

    public class LinkedList {
        Node head = null; //Head, pinakauna sa list. 
        
        //Mao ni ang insert pinakauna or head
        public void insertFirst_Can(int data){
            Node newNode = new Node(data); //Mag create ug new node ug data
            newNode.next = head; //para ang new node is mapunta sa head
            head = newNode; //
            System.out.println("Inserted "+data+" at the Head.");
        }
        
        //Insert sa tail 
        public void insertLast_Ano(int data){
            Node newNode = new Node(data); //Mag create ug new node ug data
            
            //if empty ang list then ang new node ang maging head
            if(head == null){
                head = newNode;
                System.out.println("Inserted "+data+" at the Tail(List was empty).");
                return;
                
            }
            
            Node current = head;//Ivisit or transverse niya ang last node
            while(current.next != null){
                current = current.next;
            }
            //Ilink niya ang last node sa bago na node
            current.next = newNode;
            System.out.println("Inserted "+data+" at the Tail.");
        }
        
        //Insert at position
        public void insertAtPosition_Can(int position, int data){
            Node newNode = new Node(data);//Mag create ug new node ug data
            
            if(position == 1){ //Insert sa head
                insertFirst_Can(data);
                return;
            }
            
            Node current = head;
            for(int i = 1; i < position - 1 && current != null; i++){ //Istop niya ang node before sa target position
                current = current.next;
            }
            
            if(current == null){//If ang position is wala diri
                System.out.println("Position out of bounds.");
                return;
            }
            
            newNode.next = current.next;
            current.next = newNode;
            System.out.println("Inserted "+data+" at Position "+position+".");
        }
        
        //Search Method
        public String searchItem_Jhesyl(int target){
            Node current = head;
            
            //If empty ang list
            if(head == null){
                return "The target is not found (List is empty).";
            }
            //Icheck ang head
            if(head.data == target){
                return "The target is found at the position: Head.";
            }
            //transvere the rest
            while(current != null){
                if(current.data == target){
                    if(current.next==null){ //Check if mao bani ang tail
                        return "The target is found at the position: Tail.";
                    }else{ //If dle ni mao ang tail or head then its the middle
                        return"The target is found at the position: Middle.";
                    }
                }
                current = current.next;
            }
            return "The target is not found.";
        }
        //Mao ni ang mag display sa all
        public void displayList(){
            Node current = head;
            System.out.print("Current List: ");
            while(current != null){
                System.out.print(current.data + "-> ");
                current = current.next;
            }
            System.out.println("null");
            System.out.println("============================================");
        }
        
    public static void main(String[] args) { 
    LinkedList list = new LinkedList();
    
        System.out.println("-------TESTING INSERTION-------");
        list.insertFirst_Can(15); //Testing sa insert head
        list.displayList();
         
        list.insertLast_Ano(22); //Testing sa insert Tail
        list.displayList();
        
        list.insertAtPosition_Can(2,40); //Testing sa insert Position, dapat isa ka data and kung asa nimo siya iposition
        list.displayList();
        
        list.insertAtPosition_Can(4,100); //Testing japon same ra sa taas
        list.displayList();
        
        System.out.println("\n-------TESTING SEARCH-------");
        
        //Mao nani ang taga search
        System.out.println("Searching for 15: "+list.searchItem_Jhesyl(15));
        System.out.println("Searching for 22: "+list.searchItem_Jhesyl(22));
        System.out.println("Searching for 40: "+list.searchItem_Jhesyl(40));
        System.out.println("Searching for 100: "+list.searchItem_Jhesyl(100));
    }    
}
