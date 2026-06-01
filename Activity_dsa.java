package activity_dsa;

import java.util.Scanner;
import java.util.Random;
import java.util.Arrays;

public class Activity_dsa {
    
    public static void main(String[] args) {
        Scanner an = new Scanner(System.in);
        Random rndm = new Random();
        int choice;
        
        while (true) {
            System.out.println("OPTIONS: ");
            System.out.println("1. Linear Search Algorithm");
            System.out.println("2. Binary Search Algorithm");
            System.out.println("3. Exit");
            System.out.println("Enter your choice: ");
            
            if (!an.hasNextInt()){
                System.out.println("Invalid Input! Please Try Again.");
                an.next();
                continue;
            }
            
            choice = an.nextInt();
            
            if (choice == 3) {
                System.out.println("Exiting Program...");
                an.close();
                System.exit(0);
            }
            
            if (choice !=1 && choice !=2) {
                System.out.println("Invalid!");
                continue;
            }
            
            for (int i = 1; i <= 5; i++) {
                
                
                System.out.println("\nSearch " + i);
                System.out.println("Enter Array Size: ");
                int array = an.nextInt();
                int[] arrays = generatedArray(rndm, array);
       
                System.out.println("Generated Arrays: "); 
                System.out.println(Arrays.toString(arrays));
                System.out.println("Enter element to search: ");
                
                int target = an.nextInt();
                
                long startTime = System.nanoTime();
                int resultIndex = -1;
                
                if (choice == 1) {
                    resultIndex = linearSearch(arrays, target);
                }else{
                    resultIndex = binarySearch(arrays, target);
                }
                
                long endTime = System.nanoTime();
                
                if(resultIndex != -1) {
                    System.out.println("Found at index: " +resultIndex);
                }else{
                    System.out.println("Index not found!");
                }
                System.out.println("Time taken(nanosec): " +(endTime - startTime));
                System.out.println("---------------"); 
            }
        }      
    }
    static int[] generatedArray(Random rndm, int size) {
        int[] arrays = new int[size];
        
        int currentValue = rndm.nextInt(10) + 1;
        arrays[0] = currentValue;
        
        for (int i = 1; i < size; i++) {
            currentValue += rndm.nextInt(10) +1;
            arrays[i] = currentValue;
        }
         return arrays;
    }

    public static int linearSearch(int[] array, int target) {
        
        for (int i = 0; i < array.length; i++) {
            if (array[i] == target)return i;
        }
                return -1;
        }
    
    public static int binarySearch (int[] array, int target) {
        
        int low = 0;
        int high = array.length - 1;
        
        while (low <= high) {
            int mid = (low + high) / 2;
            if (array[mid] == target) return mid;
            if (array[mid] < target) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
        
    }
}