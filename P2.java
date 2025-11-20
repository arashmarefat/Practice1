import java.util.Scanner;

public class P2 {
    public static void main(String[] args) {
        //برنامه ای بنویسید که وزن فرد را گرفته و اگر بالای 80 بود بگوید اضافه وزن دارد
        Scanner input=new Scanner(System.in);
        System.out.print("Enter Weight:");
        float Weight=input.nextFloat();
        if(Weight>80){
            System.out.print("Over Fit!");
        }
        else {
            System.out.print("Underfit");
        }
    }
}
