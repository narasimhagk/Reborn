package Practice;

import java.util.Scanner;

public class Two {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your age:");
        int age=sc.nextInt();

        if(age>1&& age<=18){
            System.out.println("Your a minor");
        }
        else{
            System.out.println("Your a Major");
        }

        for(int i=0;i<=10;i++){
            System.out.println(i);
        }
        int num=sc.nextInt();
        boolean result=isEven(num);
        System.out.println(result);
    }  
    public static boolean isEven(int num){
        return num%2==0;
    }
}
