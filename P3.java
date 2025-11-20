import java.util.Scanner;

public class P3 {
    public static void main(String[] args) {
//برنامه ای بنویسید که شعاع دایره را گرفته و مساحت ان را حساب کند و اگر مساحت بالای 50 باشد بگوید خیلی خوبه

        Scanner input=new Scanner(System.in);
        System.out.print("Enter shoa:");
        float shoa=input.nextFloat();
        float result=shoa*shoa*3.14f;
        System.out.println(result);
        if (result>50){
            System.out.print("Very Good!");
        }
        else {
            System.out.print("Bad!");
        }

    }
}
