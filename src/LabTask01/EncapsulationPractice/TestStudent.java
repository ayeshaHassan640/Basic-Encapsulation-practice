package LabTask01.EncapsulationPractice;

public class TestStudent {
    public static void main(String[] args) {
        Student s1 = new Student("Ayesha", 20, 3.9);
        Student s2 = new Student("Roohi", -5, 7.9);
        System.out.println("Students Records:");
        s1.display();
        s2.display();
        s2.setAge(22);
        s2.setGpa(3.5);
        System.out.println("After Fixing:");
        s2.display();
    }

}
