package Practice;

import java.util.Scanner;

//Constructors
public class Student {
    String name;
    int rollno;
    public Student(String name,int rollno){
        this.name=name;
        this.rollno=rollno;
    }
    public void displayInfo(){
        System.out.println("Student name: "+this.name);
        System.out.println("Student rollno: "+this.rollno);
    }
    public static void main(String[] args){
        System.out.println("Enter the details");
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter student name: ");
        String inputName=sc.nextLine();
        System.out.print("Enter student rollno: ");
        int inputRollno=sc.nextInt();

        Student s1=new Student(inputName, inputRollno);

        System.out.println("\n----Registered Details----");
        s1.displayInfo();

        sc.close();


    }
}
