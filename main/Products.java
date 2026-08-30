/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author Student
 */

import java.util.ArrayList;
import java.util.Scanner;
public class Products {
    
    static ArrayList<String>product = new ArrayList<>();
     static Scanner scanner = new Scanner(System.in);
   
    public static void DisplayMenu(){
    
              System.out.println("1. Capture a new product "); 
              System.out.println("2. Search for a product ");
              System.out.println("3. Update a product ");
              System.out.println("4. Delete a product ");
              System.out.println("5. Print report");
              System.out.println("6. Exit Application ");

     }
     
      public static void CaptureProduct(){
          System.out.println("CAPTURE A NEW PRODUCT ");

          System.out.println("**********************************");

          System.out.println("Enter the product code: ");
             String productCode = scanner.nextLine();

          System.out.println("Enter the product name: ");
             String productName = scanner.nextLine();

            

             String productCategory;
             
             while (true){
                 
             
                  System.out.println("Select the product category: ");
             System.out.println("1. Desktop Computer ");
             System.out.println("2. Laptop ");
             System.out.println("3. Tablet ");
             System.out.println("4. Printer ");
             System.out.println("5. Gaming Console ");

             System.out.println("Enter your choice: ");
             int categoryChoice = scanner.nextInt();
             scanner.nextLine();
             
            
              switch(categoryChoice){

                  case 1 -> productCategory = "Desktop Computer";
                  case 2 -> productCategory = "Laptop";
                  case 3 -> productCategory = "Tablet";
                  case 4 -> productCategory = "Printer";
                  case 5 -> productCategory = "Gaming Console";
                  default ->{ 
                      System.out.println("Invalid Product Category. Please enter a valid product category. ");
                      
                      continue;}
            }
              break;
              }
             System.out.println("Indicate the product warranty. Enter(1) for 6 months or any other key for 2 years: ");

             int warrantyChoice = scanner.nextInt();
             scanner.nextLine();

             String warranty;
              if(warrantyChoice == 1){

               warranty = "6 months";
              }
                else{
                
               warranty = "2 years";
              }

              System.out.print("Enter the product price: ");
              double productPrice = scanner.nextDouble();
              scanner.nextLine();

              System.out.println("Enter the stock level: ");
              int stockLevel = scanner.nextInt();
              scanner.nextLine();

             System.out.println("Enter the supplier: ");
             String supplier = scanner.nextLine();

         System.out.println("Product code: " + productCode);
         System.out.println("Product name: " + productName);
         System.out.println("Product category: " + productCategory);
         System.out.println("Product warranty: " + warranty);
         System.out.println("Product price: " + productPrice);
         System.out.println("Stoct level: " + stockLevel);
         System.out.println("Supplier: " + supplier);
         
         product.add(productCode);
         product.add(productName);
         product.add(productCategory);
         product.add(warranty);
         product.add(String.valueOf(productPrice));
         product.add(String.valueOf(stockLevel));
         product.add(supplier);
         SaveProduct();
         
      }
      public static void SearchProduct(){   
          System.out.println("SEARCH FOR A PRODUCT ");
          
          System.out.println("Enter the product code: ");
          String searchCode = scanner.nextLine();
          
          int index = product.indexOf(searchCode);
          
          if(index != -1){
              
              System.out.println("Product found! ");
              
              System.out.println("Product code: " + product.get(index));
              System.out.println("Product name: " + product.get(index + 1));
              System.out.println("Product category: " + product.get(index + 2));
              System.out.println("Product warranty: " + product.get(index + 3));
              System.out.println("Product Price: " + product.get(index + 4));
              System.out.println("Stoct level: " + product.get(index + 5));
              System.out.println("Supplier: " + product.get(index + 6));
             
          }
          else{
              System.out.println("Product not found");
          }
      }
      public static void UpdateProduct(){
          System.out.println("UPDATE A PRODUCT ");
          
          System.out.println("Enter the product code: ");
          String searchCode = scanner.nextLine();
          
          int index = product.indexOf(searchCode);
          
          if(index != -1){
              System.out.println("Product found! ");
              
              System.out.println("Enter the new product name: ");
              String productName = scanner.nextLine();
              product.set(index + 1, productName);
              
               System.out.println("Select the new product category: ");
               System.out.println("1. Desktop Computer ");
               System.out.println("2. Laptop ");
               System.out.println("3. Tablet ");
               System.out.println("4. Printer ");
               System.out.println("5. Gaming Console ");
               
               System.out.println("Enter your choice: ");
               int categoryChoice = scanner.nextInt();
               scanner.nextLine();
               
               String productCategory;
               switch(categoryChoice){
                   case 1 -> productCategory = "Desktop";
                   case 2 -> productCategory = "Laptop";
                   case 3 -> productCategory = "Tablet";
                   case 4 -> productCategory = "Printer";
                   case 5 -> productCategory = "Gaming Console";
                      default -> {
                          productCategory = (String) product.get(index + 2);
                          System.out.println("Invalid choice Category unchanged. ");
                  }
               }
               product.set(index + 2,productCategory);
               
               System.out.println("Do you want to update the warranty? ");
               System.out.println("Enter (Y) for yes and (N) for no:  ");
               String warrantychoice = scanner.nextLine();
               
               if(warrantychoice.equalsIgnoreCase("Y")){
               
               
               System.out.println("Indicate the new product warranty. Enter(1) for 6 months or (2) for 12 months: ");
               int warrantyChoice = scanner.nextInt();
               scanner.nextLine();
              
              String warranty;
              

        switch(warrantyChoice){
                  case 1 -> warranty = "6 months";
                  case 2 -> warranty = "12 months";
                  default -> {  
                      warranty = (String)product.get(index + 3);
                      System.out.println("Invalid choice.Warranty unchanged. ");
                  }
                  }
              
               
              product.set(index + 3, warranty);
               }
               
               System.out.println("Do you want to update the product price? ");
               System.out.println("Enter (Y) for yes and (N) for no:  ");
               
               
               String productprice = scanner.nextLine();
               
               if(productprice.equalsIgnoreCase("Y")){
              
              
              System.out.println("Enter the new product price: ");
              double productPrice = scanner.nextDouble();
              scanner.nextLine();
               
              product.set(index + 4,String.valueOf(productPrice));
               }
               
                System.out.println("Do you want to update the stocklevel? ");
               System.out.println("Enter (Y) for yes and (N) for no:  ");
               String stocklevel = scanner.nextLine();
               
               if(stocklevel.equalsIgnoreCase("Y")){
               
               
              System.out.println("Enter new stock level: ");
              int stockLevel = scanner.nextInt();
              scanner.nextLine();
              
              product.set(index + 5,String.valueOf(stockLevel));
               }
              System.out.println("Enter new supplier: ");
              String supplier = scanner.nextLine();
              
              product.set(index + 6,String.valueOf(supplier));
              
              System.out.println("Product updated successfully");
          }else{
              System.out.println("Product not found");
              
          }
          
          
      }
      
      public static void DeleteProduct(){
          System.out.println("Delete A PRODUCT ");
          
          System.out.println("Enter the product code: ");
          String searchCode = scanner.nextLine();
          
          int index = product.indexOf(searchCode);
          if(index != -1){
              System.out.println("Product found! "); 
               System.out.println("Are you sure you want to delete this product this product : ");
               System.out.println(" Enter (Y) for yes and (N) for no :");
              String confirmation = scanner.nextLine();
          
          if(confirmation.equalsIgnoreCase("Y")){
              product.remove(index);
              product.remove(index);
              product.remove(index);
              product.remove(index);
              product.remove(index);
              product.remove(index);
              product.remove(index);
              
              System.out.println("Product deleted successfully! ");
          }
          else{
               System.out.println("Product not deleted. ");
          }
          }else{
           System.out.println("Product not found. ");
          }
      }
      
      
      
      public static void PrintReport() {

    System.out.println("PRODUCT REPORT");
    System.out.println("==================================================");

    int productCount = product.size() / 7;
    double totalValue = 0;

    for (int i = 0; i < product.size(); i += 7) {

        System.out.println("PRODUCT " + ((i / 7) + 1));
        System.out.println("--------------------------------------------------");

        System.out.println("PRODUCT CODE >> " + product.get(i));
        System.out.println("PRODUCT NAME >> " + product.get(i + 1));
        System.out.println("PRODUCT CATEGORY >> " + product.get(i + 2));
        System.out.println("PRODUCT WARRANTY >> " + product.get(i + 3));
        System.out.println("PRODUCT PRICE >> " + product.get(i + 4));
        System.out.println("PRODUCT LEVEL >> " + product.get(i + 5));
        System.out.println("PRODUCT SUPPLIER >> " + product.get(i + 6));

        System.out.println("--------------------------------------------------");

        double price = Double.parseDouble(product.get(i + 4));
        totalValue += price;
    }

    double averageValue = 0;

    if (productCount > 0) {
        averageValue = totalValue / productCount;
    }

    System.out.println("==================================================");
    System.out.println("TOTAL PRODUCT COUNT: " + productCount);
    System.out.println("TOTAL PRODUCT VALUE: R " + totalValue);
    System.out.println("AVERAGE PRODUCT VALUE: R " + averageValue);
    System.out.println("==================================================");
}
       
       public static void ExitApplication(){
       
       System.out.println(" Thank you for using Extrem It Products. ");
       System.exit(0);
       }
       
       public static void SaveProduct(){
       
           System.out.println("Product details succesfully saved. ");
       }

}

    
   
