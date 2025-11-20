import java.util.Scanner;

public class P7 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Please enter your age:");
        int a=input.nextInt();
        if (a>18){
            System.out.println("Ok");
        } else if (a==18) {
            System.out.print(" 2 mah bad!");

        }
        else {
            System.out.print("NO");
        }
    }
}
