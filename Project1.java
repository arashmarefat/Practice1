import java.util.Scanner;

public class Project1 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter shekl ----> circle rectangle triangle:");
        String a=input.next();
        if (a.equals("circle")){
            System.out.println("Please enter Shoa:");
            float shoa=input.nextFloat();
            if (shoa>0){
                float MasahatDayere=shoa*shoa*3.14f;
                System.out.println("Masahat Dayere is:"+MasahatDayere);
            }
            else {
                System.out.println("A number smaller than zero is not accepted!");
            }
        } else if (a.equals("rectangle")) {
            System.out.println("Enter tool:");
            float tool=input.nextFloat();
            System.out.println("Enter arz:");
            float arz=input.nextFloat();
            if (tool>10 && arz>10){
                float MasahatMostatil=tool*arz;
                System.out.println("Masahat mostatil:"+MasahatMostatil);
            }
            else {
                System.out.println("Tow number smaller than ten is not accepted!");
            }
        } else if (a.equals("triangle")) {
            System.out.println("Enter qaede:");
            float qaede=input.nextFloat();
            System.out.println("Enter Ertefa:");
            float Ertefa=input.nextFloat();
            if (qaede>5 && qaede<20){
                float Mohitmosalas=(qaede*Ertefa)/2;
                System.out.println("MohitMosalas is:"+Mohitmosalas);
            }
            else {
                System.out.println("The qaede should not be more than 20 and less than 5!");
            }
        }
    }
}
