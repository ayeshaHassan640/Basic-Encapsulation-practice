package LabTask01;

public class Main {
    public static void main(String[] args) {
        // Create points
        Point p1 = new Point();         // default (0,0)
        Point p2 = new Point(3, 4);// parameterized
        // Display points
        p1.display();
        p2.display();

        // Change values
       p1.SetX(6);
       p1.SetY(8);
        p1.display();
        p2.display();
    }
}