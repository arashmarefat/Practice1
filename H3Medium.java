import java.util.Scanner;

public class H3Medium {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Please enter one number:");
        float a=input.nextFloat();
        if (a>0){
            System.out.print("The number is negative.");
        }
        else {
            System.out.print("The number is positive.");
        }
    }
}
