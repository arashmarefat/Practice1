import java.util.Scanner;

public class P1 {
    public static void main(String[] args) {

        Scanner input=new Scanner(System.in);
        System.out.print("Enter your age:");
        int age=input.nextInt();
        if(age>18){
            System.out.print("passed!");
        }
         else {
             System.out.print("failed!");
        }
    }
}
