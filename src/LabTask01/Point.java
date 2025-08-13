package LabTask01;

public class Point {
    //Attributes
    private double x;
    private double y;

    // Default constructor
    //to set initial values
    public Point() {
        this.x = 0.0;
        this.y = 0.0;
    }
    public Point(double x,double y){
        this.x=x;
        this.y=y;
    }
    public double GetX(){
        return x;
    }

    public double getY() {
        return y;
    }
    public void SetX(double x){
        this.x=x;
    }
    public void SetY(double y){
        this.y=y;
    }
    //Method to display the point

    public void display() {
        System.out.println("(" + x + ", " + y + ")");
    }

}
