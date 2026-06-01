import java.util.InputMismatchException; 
import java.util.Scanner;

//Hashing Activity
/**
* The InputMismatchException at the top:
* Handles inputMismatch, negative keys, integer overflow on squaring, out of bounds direct hashing, 
* table full conditions and infinite probing loops in quadratic probing.
*/
public class HashingActivity {
    
    private static final int TABLE_SIZE = 100; //I use integer wrapper class in order to make the empty slots as 'null' by default.
    private Integer[] hashTable;
    private int currentSize;
    private Scanner scanner;
    
    public HashingActivity() {
        hashTable = new Integer[TABLE_SIZE];
        currentSize = 0;
        scanner = new Scanner(System.in);
    }
    
    public static void main(String[] args) {
        HashingActivity Hash = new HashingActivity();
        Hash.runMenu();
    }
    /**
     * This is the interactive menu loop. 
     * It handles user navigation and catches input error (if the user input the wrong value) 
     * It helps prevent the program from crashing.
     */
    
    public void runMenu(){
        while(true){
            System.out.println("\n==============================================");
            System.out.println("          HASHING TABLE OPERATIONS MENU         ");
            System.out.println("================================================");
            System.out.println("1. Insert A Key");
            System.out.println("2. View Hash Table");
            System.out.println("3. Exit");
            System.out.print("Select An Option:");
            
            try {
                int choice = scanner.nextInt();
                switch (choice) {
                    case 1:
                        handleInsertionPrompt();
                        break;
                    case 2:
                        displayTable();
                        break;
                    case 3:
                        System.out.println("Exiting...");
                        scanner.close();
                        return;
                    default:
                        System.out.println("Invalid Choice. Please Select From 1 to 3 only!");
                }
            } catch (InputMismatchException e){
                System.out.println("Error: Invalid Input. Please Enter A Valid Integer.");
                scanner.nextLine();
            }
        }
    }
    /**
     * Now this part gathers data for insertion: The key, hashing method and the probing method.
     */
    
    private void handleInsertionPrompt(){
        if (currentSize >= TABLE_SIZE) {
            System.out.println("Error: The Hash Table Is Completely Full!");
            return;
        }
        
        try{
            System.out.print("\nEnter An Integer Key To Insert: ");
            int key = scanner.nextInt();
            
            System.out.println("\n==========SELECT HASHING METHOD==========");
            System.out.println("1. Direct Method                 2. Subtraction Method");
            System.out.println("3. Modulo-Division Method        4. Digit Extraction Method");
            System.out.println("5. Mid-square Method             6. Folding Shifting");
            System.out.println("7. Folding Boundary              8. Rotation Method");
            System.out.print("Choose (1-8): ");
            int hashChoice = scanner.nextInt();
            
            System.out.println("\n==========SELECT COLLISION RESOLUTION==========");
            System.out.println("1. Linear Probing");
            System.out.println("2. Quadratic Probing");
            System.out.print("Choose (1-2): ");
            int probeChoice = scanner.nextInt();
            
            insertKey(key, hashChoice, probeChoice);
        }catch (InputMismatchException e){
            System.out.println("Error: Input Must Be A Valid Integer.");
            scanner.nextLine();
        }
    }
    /**This is for calculating the hash, handling collisions and saving the key.
     */
    
    private void insertKey(int Key, int hashChoice, int probeChoice){
        int initialIndex = -1;
        
        //First is calculating initial hash index
        switch (hashChoice){
            case 1: 
                initialIndex = directMethod(Key);
                break;
            case 2:
                initialIndex = subtractionMethod(Key);
                break;
            case 3: 
                initialIndex = moduloDivision(Key);
                break;
            case 4:
                initialIndex = digitExtraction(Key);
                break;
            case 5: 
                initialIndex = midSquare(Key);
                break;
            case 6:
                initialIndex = foldingShifting(Key);
                break;
            case 7: 
                initialIndex = foldingBoundary(Key);
                break;
            case 8:
                initialIndex = rotationMethod(Key);
                break;
            default:
                System.out.println("Invalid Hashing Method Selected.");
                return;
    }
        //Here, this validates if index is out of bounds especially on direct method
        if (initialIndex < 0 || initialIndex >= TABLE_SIZE){
            System.out.println("Error: Calculated Index (" +initialIndex+") is out of table bounds (0-99).Key cannot be inserted with this method.");
            return;
        }
        
        //Next, Checks for collision & Apply Probing
        boolean collisionOccured = false;
        int finalIndex = initialIndex;
        
        if (hashTable[initialIndex] != null){
            collisionOccured = true;
            finalIndex = resolveCollision(initialIndex, probeChoice);
        }
        
        //Finalize Insertion
        if(finalIndex != -1){
            hashTable[finalIndex] = Key;
            currentSize++;
            
            //This is where the result is shown
            System.out.println("\n===========INSERTION RESULT============");
            System.out.printf("%-15s: %d\n","Key", Key);
            System.out.printf("%-15s: %d\n","Calculated Index", initialIndex);
            System.out.printf("%-15s: %s\n","Collision?", (collisionOccured? "YES" : "NO"));
            System.out.printf("%-15s: %d\n","Final Index", finalIndex);
        }else{
            System.out.println("Error: Could not resolve collision. Table might be effectively full for this probing method");
        }
    }
    /**
     * Here it will resolve collision using either Linear or Quadratic Probing
     * 
     */
    
    private int resolveCollision(int initialIndex, int probeChoice){
        int index = initialIndex;
        int i = 1;
    
        //Here it serves as the safety limit where it prevents infite loops
        //in quadratic probing when the table isn't heavily loaded but slots are missed.
        while(hashTable [index] != null && i<= TABLE_SIZE){
            if(probeChoice == 1){
                //Linear Probing: (hash + 1) % N(number of table size)
                index = (initialIndex + i) % TABLE_SIZE;
            }else if(probeChoice == 2){
                //Quadractic Probing: (hash +i^2)%N
                index = (initialIndex + (i*i)) % TABLE_SIZE;
            }else{
                System.out.println("Invalid Probing Method");
                return -1;
            }
            i++;
        }
        return (hashTable[index] == null) ? index : -1;
    }
    /**Methods:
     * 1. Direct Method where the key itself is the index.
     * if not fit in 0-99 bounds then it will return -1
     */
    private int directMethod(int Key){
        if(Key >= 0 && Key < TABLE_SIZE){
            return Key;
        }
        return -1;
    }
    //2. Subraction Method which subtracts a user-defined offset from the key.
    private int subtractionMethod(int Key){
        System.out.print("Enter The Subtraction Offset: ");
        int offset = scanner.nextInt();
        return Math.abs(Key - offset) % TABLE_SIZE;
    }
    //3. Modulo-Division where Key % Table Size(its reminder is the answer. If no reminder then 0)
    private int moduloDivision(int Key){
        return (Math.abs(Key)%TABLE_SIZE);
    }
    //4. Digit Extraction Method which extracts the first and last digit of the key.
    private int digitExtraction(int Key){
        String keyStr = String.valueOf(Math.abs((long) Key)); //I use long to avoid Min_value to overflow
        if(keyStr.length()==1){
            return Integer.parseInt(keyStr + keyStr) % TABLE_SIZE;
        }
        char first = keyStr.charAt(0);
        char last = keyStr.charAt(keyStr.length()-1);
        String extracted = ""+first+last;
        return Integer.parseInt(extracted) % TABLE_SIZE;
    }
    //5. Mid-square Method where you square the key and take the middle 2 digits.
    private int midSquare(int Key){
        long squared = (long) Key*Key; //This is to prevent integer overflow
        String sqStr = String.valueOf(squared);
        
        //Leads zero to ensure even length for reliable middle extraction
        if (sqStr.length() % 2 !=0){
            sqStr = "0" +sqStr;
        }
        if(sqStr.length()<2) 
            return Integer.parseInt(sqStr); //This fallback for small numbers
        
        int midIndex = sqStr.length()/2;
        String midDigits = sqStr.substring( midIndex - 1, midIndex +1);
        return Integer.parseInt(midDigits) % TABLE_SIZE;
    }
    //6.Folding Shifting is where you split numbers into 2 digit chunkc and sum them.
    
    private int foldingShifting(int Key){
       String keyStr = String.valueOf(Math.abs((long) Key));
       int sum =0;
       
       for(int i = 0; i <keyStr.length(); i += 2){
           int endIndex = Math.min(i+2, keyStr.length());
           String chunk = keyStr.substring(i, endIndex);
           sum += Integer.parseInt(chunk);
       }
       return sum%TABLE_SIZE;
    }
    
    //7. Folding Boundary is like folding shifting but reverse the outermost chunks.
    private int foldingBoundary(int Key){
        String keyStr = String.valueOf(Math.abs((long) Key));
        if (keyStr.length()<=2)
            return moduloDivision(Key);
        
        int sum = 0;
        for(int i = 0; i <keyStr.length(); i += 2){
            int endIndex = Math.min(i+2, keyStr.length());
            String chunk = keyStr.substring(i, endIndex);
            
            if(i == 0|| endIndex == keyStr.length()){
                chunk = new StringBuilder(chunk).reverse().toString();
            }
            sum += Integer.parseInt(chunk);
        }
        return sum% TABLE_SIZE;
    }
    //8. Rotation Method is where you move the rightmost digit to the front, then modulo.
    private int rotationMethod(int Key){
        String keyStr = String.valueOf(Math.abs((long) Key));
        if(keyStr.length() <= 1)
            return moduloDivision(Key);
        
        char lastDigit = keyStr.charAt(keyStr.length()-1);
        String rotatedStr = lastDigit + keyStr.substring(0, keyStr.length()-1);
        
        //This will parse back to long in case of large numbers, then modulo
        return (int) (Long.parseLong(rotatedStr)%TABLE_SIZE);
    }
    //This is a helper to visualize the table for testing purposes.
    private void displayTable(){
        System.out.println("\n================CURRENT HASH TABLE SIZE================");
        System.out.println("Occupied Slots: "+currentSize +"/"+TABLE_SIZE);
        for(int i = 0; i < TABLE_SIZE; i++){
            if(hashTable[i] != null){
                System.out.printf("Index [%02d] -> Key: %d\n",i, hashTable[i]);
            }
        }
        if(currentSize == 0){
            System.out.println("The table is entirely empty.");
        }
    }
}