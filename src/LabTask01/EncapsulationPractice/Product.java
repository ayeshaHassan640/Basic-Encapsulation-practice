/*Ek Product class banao jisme:
private fields: productName, price, quantity
agar price < 0 ya quantity < 0 ho to invalid message aaye
ek method displayProduct() likho jo saara data print kare
👉 main me ek valid aur ek invalid product test karo/*

 */
package LabTask01.EncapsulationPractice;

public class Product {
    private String productName;
    private int price;
    private int quantity;

    public Product(String productName,int price,int quantity){
        this.productName=productName;
        setPrice(price);
        setQuantity(quantity);
    }
    //Setters
    public void setPrice(int price){
        if (price<0){
            System.out.println("Invalid");
        }
        else{
            this.price=price;
        }
    }
    public void setQuantity(int quantity){
        if (quantity<0){
            System.out.println("Invalid");
        }
        else{
            this.quantity=quantity;
        }
    }
    public void display(){
        System.out.println("Produnct Name:" + productName);
        System.out.println("Price:" + price);
        System.out.println("Quantity:" + quantity);
    }

}
