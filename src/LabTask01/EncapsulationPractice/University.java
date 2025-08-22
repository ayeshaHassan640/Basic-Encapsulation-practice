/*Q3. University Class (Advance)
Ek University class banao jisme:
private fields: name, totalStudents, ranking
totalStudents kabhi bhi negative na ho
ranking sirf 1 se 100 ke beech valid ho
ek method displayInfo() jo sari info print kare
👉 main me ek sahi aur ek ghalat data set karke check karo.*/

package LabTask01.EncapsulationPractice;

import java.sql.SQLOutput;

public class University {
    private String name;
    private int totalStudents;
    private int ranking;

    public University(String name,int totalStudents,int ranking){
        this.name=name;
        setTotalStudents(totalStudents);
        setRanking(ranking);
    }
    //Getters
    public String getName(){
        return name;
    }
    public int getTotalStudents(){
        return totalStudents;
    }
    public int getRanking(){
        return ranking;
    }
    //Setters
    public void setTotalStudents(int totalStudents){
        if(totalStudents<0){
            System.out.println("Enter Valid Number");
        }
        else{
            this.totalStudents=totalStudents;
        }
    }
    public void setRanking(int ranking){
        if(ranking>=1 && ranking<=100){
            this.ranking=ranking;
        }
        else{
            System.out.println("Enter Valid Number");
        }
    }

    public void display(){
        System.out.println("University Name: " + getName());
        System.out.println("Total No of Students: " + getTotalStudents());
        System.out.println("Ranking :" +getRanking());
    }
}
