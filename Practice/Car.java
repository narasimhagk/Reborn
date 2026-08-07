package Practice;
import java.util.Scanner;

class Car{
    String carName;
    int speed;
    void myCar(){
        System.out.println("Car Name: "+carName+" "+"Speed: "+speed);
    }

    public static void main(String[] args){
        Car c=new Car();
        Scanner sc=new Scanner(System.in);
        c.carName=sc.next();
        c.speed=sc.nextInt();
        c.myCar();
    }
}