package LabTask01.EncapsulationPractice;

public class TestProduct{
    public static void main(String[] args) {
        Product p1=new Product("Comb",250,5);
        Product p2=new Product("Hair Oil", -76, -34);
        p1.display();
        p2.display();
        System.out.println("After Fixing");
        p2.setPrice(500);
        p2.setQuantity(2);
        p2.display();
    }
}
