import java.util.Scanner;

public class H4Hard {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Please enter tow number:");
        System.out.print("Enter number one:");
        float a=input.nextInt();
        System.out.print("Enter number tow:");
        float b=input.nextFloat();
        if (a>b){
            System.out.print("The first number is greater than the second number!");
        }
        else {
            System.out.print("The second number is greater than the first number.");
        }
    }
}
