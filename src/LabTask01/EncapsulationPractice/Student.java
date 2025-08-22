//👉 In main, try setting age = -5 and gpa = 5.0. Show how encapsulation prevents invalid data.
package LabTask01.EncapsulationPractice;
public class Student {
    private String name;
    public int age;
    private  double gpa;
    public Student(String name,int age, double gpa){
        this.name=name;
        setAge(age);
        setGpa(gpa);
    }
    //Setters
    public void setAge(int age) {
        if (age <= 0) {
            System.out.println("age should must be greater than zero");
        }
        else{
            this.age = age;
        }
    }
    public  void setGpa(double gpa){
        if (gpa>0.00 && gpa<4.00){
            this.gpa = gpa;
        }
        else{
            System.out.println("Invalid gpa");
        }
    }
    public double getGpa(){
        return gpa;
    }
    public int getAge(){
        return  age;
    }
    public String getName() {
        return name;
    }
    public void display(){
        System.out.println("Name:" + getName());
        System.out.println("Age:" + getAge());
        System.out.println("Gpa:" +getGpa());
    }
}

