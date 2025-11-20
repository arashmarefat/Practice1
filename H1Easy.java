import java.util.Scanner;

public class H1Easy {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Please enter shoa:");
        float shoa=input.nextFloat();
        if (shoa>22){
            float masahat=shoa*shoa*3.14f;
            System.out.println("Masahat is:"+masahat);
            float mohit=shoa*2*3.14f;
            System.out.println("mohit is:"+mohit);
        }
        else {
            System.out.print("!!!");
        }


    }
}
