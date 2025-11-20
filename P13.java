import java.util.Scanner;

public class P13 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter 2 number.");
        System.out.print("Enter number1:");
        float a=input.nextFloat();
        System.out.print("Enter number2:");
        float b=input.nextFloat();
        float result=0;
        System.out.print("Please enter Character * / + - %:");
        String c=input.next();
        if (c.equals("*")){
            result=a*b;
            System.out.print(result);
        }
        else if (c.equals("/")){
            result=a/b;
            System.out.print(result);
        }
        else if (c.equals("+")){
            result=a+b;
            System.out.print(result);
        }
        else if (c.equals("-")){
            result=a-b;
            System.out.print(result);
        }
        else if (c.equals("%")){
            result=a%b;
            System.out.print(result);
        }
        else {
            System.out.print("No Characre:");
        }

    }
}
