import java.util.Scanner;

public class P10 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter Math Score:");
        float M=input.nextFloat();
        System.out.print("Enter Science Score:");
        float S=input.nextFloat();
        float Moadel=(M+S)/2;
        System.out.println("Moadel is: "+Moadel);
        if (Moadel>0 && Moadel<10){
            System.out.print("Failed");
        } else if (Moadel>10 && Moadel<15) {
            System.out.print("Talash bishtar!");
        } else if (Moadel>15 && Moadel<17) {
            System.out.print("Good");
        } else if (Moadel>17 && Moadel<=20) {
            System.out.print("Greate");
        }
        else {
            System.out.print("!!!!!");
        }
    }
}
