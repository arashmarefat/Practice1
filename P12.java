import java.util.Scanner;

public class P12 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter one number:");
        float a=input.nextFloat();
        if (a%3==0 && a%5==0){
            System.out.print("Adad bar 15 Bakhsh pazir ast!");
        }
        else {
            System.out.print("Adad bar 15 Bakhsh pazir nist!");
        }
    }
}
