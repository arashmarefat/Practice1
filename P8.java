import java.util.Scanner;

public class P8 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Moadel and Enzebat.");
        System.out.println("Enter Moadel:");
        float Moadel=input.nextFloat();
        System.out.println("Enter Enzebat:");
        float Enzebat=input.nextFloat();
        if (Moadel>17 && Enzebat>19){
            System.out.print("OK");
        }
        else {
            System.out.print("Noo");
        }

    }
}
