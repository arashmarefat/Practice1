import java.util.Scanner;

public class P11 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter one number:");
        float a=input.nextFloat();
        if (a%2==0){
            System.out.print("Zog");
        }
        else {
            System.out.print("Fard");
        }
    }
}
