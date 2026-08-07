package Practice;

import java.util.Scanner;

public class Three {
    String brand;
    int speed;
    void drive(){
        System.out.println(brand+" is driving at "+speed+"km/h");   
    }
    public static void main(String[] arsgs){
        System.out.println("Enter details: ");
        Scanner sc=new Scanner(System.in);
        Three y=new Three();
        y.brand=sc.next();
        y.speed=sc.nextInt();
        y.drive();

    }
}
