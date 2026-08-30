/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package main;

/**
 *
 * @author Student
 */

import java.util.Scanner;

public class Main {

   static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
      System.out.println("BRIGHT FUTURE TECHNOLOGIES APPLICATION ");
      
        System.out.println("***************************************");
        
        
       
        
        while (true){
            
            System.out.println("Enter (1) to launch menu or any other key to exit: ");
      
        String launch = scanner.nextLine();
        
        if(!launch.equals("1")){
            
           System.out.println("Exiting application ...");
           break;
        }
        
            Products.DisplayMenu();
        
        System.out.println("Please enter your choice: ");
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        switch (choice){
        
            case 1 -> Products.CaptureProduct();
            
            case 2 -> Products.SearchProduct();
            case 3 -> Products.UpdateProduct();
            case 4 -> Products.DeleteProduct();
            
            case 5 -> Products.PrintReport();
            
            case 6 -> Products.ExitApplication();
            
            default -> System.out.println(" Invalid choice ");
        }
        }   
        }
    }

    

    

