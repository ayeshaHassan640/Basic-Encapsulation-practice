package LabTask01.EncapsulationPractice;

public class TestUniversity {
    public static void main(String[] args) {
        University uni1 = new University("University of Karachi", 40000, 2);
        University uni2 = new University("Ned", -800, 500);
        uni1.display();
        uni2.display();
        uni2.setTotalStudents(700);
        uni2.setRanking(5);
        System.out.println("Problem Fixed");
        uni2.display();
    }
}
