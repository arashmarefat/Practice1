import java.util.Scanner;

public class P9 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter vazn:");
        float vazn=input.nextFloat();
        System.out.print("Enter qad:");
        float qad=input.nextFloat();
        float BMI=vazn/(qad*qad);
        if (BMI<15){
            System.out.print("Kambod vazn!");
        } else if (BMI>15 && BMI<25) {
            System.out.print("Normal");
        } else if (BMI>25 && BMI<35) {
            System.out.print("Fat!");
        }
        else {
            System.out.print("Unnormal");

    }
    }
}
