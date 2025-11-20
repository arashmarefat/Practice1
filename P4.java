import java.util.Scanner;

public class P4 {
    public static void main(String[] args) {
  //برنامه ای بنویسید که شعاع دایره را گرفته و اگر شعاع بزرگتراز صفرباشد، مساحت ان را محاسبه و نمایش دهد

     Scanner input=new Scanner(System.in);
     System.out.print("Please enter shoa:");
     float Shoa=input.nextFloat();
     if (Shoa>0){
         float result=Shoa*Shoa*3.14f;
         System.out.print("Masahat is:"+result);
     }
     else {
         System.out.print("Failed");
     }
    }
}
