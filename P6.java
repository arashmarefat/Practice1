import java.util.Scanner;

public class P6 {
    public static void main(String[] args) {
        // برنامه ای بنویسید که دوعدد از کاربر گرفته و میانگین انها را محاسبه کند
        Scanner input=new Scanner(System.in);
        System.out.println("Enter 2 number.");
        System.out.print("Enter number1:");
        float number1=input.nextFloat();
        System.out.print("Enter number2:");
        float number2=input.nextFloat();
        float result=number1+number2;
        float result2=result/2;
        System.out.print(result2);
    }
}
