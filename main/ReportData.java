/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

   

/**
 *
 * @author Student
 */
public class ReportData {
    
    private String productCode;
    private String productName;
    private String productCategory;       
    private String warranty;
    private double productPrice;      
    private int stockLevel;  
    private String supplier;


public String getProductCode(){
return productCode;   
}
public void setProductCode(String productCode){
this.productCode = productCode;
}

public String getProductName(){
return productName;   
}
public void setProductName(String productName){
this.productName = productName;
}

public String getProductCategory(){
return productCategory;   
}
public void setProductCategory(String productCategory){
this.productCategory = productCategory;
}

public String getWarranty(){
return warranty;   
}
public void setWarranty(String warranty){
this.warranty = warranty;
}

public double getProductPrice(){
return productPrice;   
}
public void setProductPrice(double productPrice){
this.productPrice = productPrice;
}

public int getStockLevel(){
return stockLevel;   
}
public void setStockLevel(int stockLevel){
this.stockLevel = stockLevel;
}

public String getSupplier(){
return supplier;   
}
public void setSupplier(String supplier){
this.supplier = supplier;
}
}