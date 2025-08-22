package LabTask01.EncapsulationPractice;

public class Employee {
    private String name;
    private int id;
    private double Salary;

    public Employee(String name,int id,double Salary){
        this.id = id;
        this.name = name;
        setSalary(Salary); // salary validation through setter
    }

    //Getters
    public String getName(){
        return  name;
    }
    public int getId(){
        return  id;
    }
    public double getSalary() {
        return Salary;
    }
    //Setters
    public void setName(String name){
        this.name=name;
    }
    public void setId(int id){
        this.id=id;
    }
    public void setSalary(double salary) {
        if (salary < 0) {
            System.out.println("❌ Invalid salary, cannot be negative!");
        } else {
            this.Salary =salary;
        }
    }
        public void display(){
        System.out.println("Details of Employee");
        System.out.println("Name:" + name );
        System.out.println("id:" + id );
        System.out.println("Salary:" + Salary );
    }
}


