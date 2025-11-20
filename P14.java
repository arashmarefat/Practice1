import java.util.Scanner;

public class P14 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter the price of the first item:");
        float item1=input.nextFloat();
        System.out.println("Enter the price of the second item:");
        float item2=input.nextFloat();
        float result=item1+item2;
        float result2=result-(0.02f*result);
        System.out.print(result2);
        if (result2>100000 && result2<300000){
            System.out.println("Takhfif darad!");
        }
        else {
            System.out.println("Takhfif Nadarad!");
        }
    }
}
