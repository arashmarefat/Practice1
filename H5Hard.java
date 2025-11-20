import java.util.Scanner;

public class H5Hard {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter your math score:");
        float math=input.nextFloat();
        System.out.print("Enter your science score:");
        float scince=input.nextFloat();
        float result=2/(math*scince);
        System.out.println("Moadel"+result);
        if (result>17){
            System.out.println("Pass!");
        }
        else {
            System.out.println("No!");
        }
    }
}
