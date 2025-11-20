import java.util.Scanner;

public class P5 {
    public static void main(String[] args) {
        //برنامه ای بنویسید که قد و وزن فرد را گرفته و
        // اگر قد وی بالا 180 باشد ، بگویید میتواند به مسابقه برود و bmi وی را حساب کنید
        Scanner input=new Scanner(System.in);
        System.out.print("Enter Hight:");
        float hight=input.nextFloat();
        System.out.print("Enter Weight:");
        float weight=input.nextFloat();
        if (hight>180){
            System.out.print("Ok");
            float result=weight/(hight*hight);
        }
        else {
            System.out.print("No");
        }

    }
}
