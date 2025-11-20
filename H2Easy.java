import java.util.Scanner;

public class H2Easy {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Please enter tool:");
        float tool=input.nextFloat();
        System.out.print("Please enter Arz:");
        float arz=input.nextFloat();
        float Masahat=tool*arz;
        if (Masahat>100){
            System.out.println("Masahat is:"+Masahat);
            System.out.print("This land is suitable for agriculture.");
        }
        else {
            System.out.print("!!!");
        }
    }
}
