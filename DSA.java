package dsa;

import java.util.Scanner;
import java.util.Random;
import java.util.Arrays;

public class DSA {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random randm =  new Random();
        int choice;
        
        while(true){
            System.out.print("\n========== MENU =======\n");
            System.out.println("1. Linear Search Algorithm");
            System.out.println("2. Binary SEarch Algorithm");
            System.out.println("3. Exit");
            System.out.println("Enter your choice: ");
            
            if(!sc.hasNextInt()){
                System.out.println("Invalid Input! Please Input Correctly.");
                sc.next();
                continue;               
            }
            
            choice = sc.nextInt();
            
            if(choice == 3){
                System.out.println("Exiting program...");
                break;
            }
            
            if(choice != 1 && choice != 2){
                System.out.println("Invalid Choice!");
                continue;
            }
            
            for(int i = 1; i <= 5; i++){
                
                
                System.out.println("Array #" + i);
                System.out.println("Enter Array Size:");
                int array = sc.nextInt();
                
                int[] arr = generatedArray(randm, array);
                
                System.out.println("Generated Arrays: ");
                System.out.println(Arrays.toString(arr));
                
                System.out.println("Enter element to search: ");
                int target = sc.nextInt();
                
                long startTime = System.nanoTime();
                int resultIndex = -1;
                
                if(choice==1){
                    resultIndex = linearSearch(arr, target);
                }else{
                   resultIndex = binarySearch(arr, target);
                }
                long endTime = System.nanoTime();
                
                if(resultIndex != -1){
                    System.out.println("Found at index: "+ resultIndex);
                }else{
                    System.out.println("Index Not Found!");
                }
                System.out.println("Time taken(nanosec): "+ (endTime - startTime));
                System.out.println("============================");
                
            }
        }
        sc.close();
    }
    
    static int[] generatedArray(Random randm, int size){
        int[] arr = new int[size];
        
        int currentValue = randm.nextInt(10) + 1;
        arr[0] = currentValue;
        
        for(int i = 1; i < size; i++){
            currentValue += randm.nextInt(10)+1;
            arr[i] = currentValue;
        }
        return arr;
    }
    
    //FOR LINEAR SEARCH ALGORITHM
    public static int linearSearch(int[] arr, int target){
        for(int i = 0; i < arr.length; i++){
            if(arr[i] == target) return i;
        }
                return - 1;
                
            
        }
    
    //FOR BINARY SEARCH ALGORITHM
    public static int binarySearch(int[] arr, int target){
        int low =0;
        int high = arr.length-1;
        
        while(low<=high){
            int mid = low + (high - low)/2;
            if(arr[mid] == target) return mid;
            if(arr[mid] < target) low = mid +1;
            else high = mid - 1;
        }
        return -1;
    
}
}
