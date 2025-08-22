package LabTask01.EncapsulationPractice;

public class EmployeeTest {
    public static void main(String[] args) {
        Employee e1 = new Employee("Ayesha", 6033, 39000);
        Employee e2 = new Employee("Alice", 5766, -6);
        System.out.println("Employee's Records");
        e1.display();
        e2.display();
        e2.setSalary(60000);
        e2.display();
    }
}
