import java.util.Scanner;

public class timer_calculator{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("---555 timer calculator---");

        System.out.println("enter the R1 value: ");
        double R1= sc.nextDouble();

        System.out.println("enter the R2 value: ");
        double R2 = sc.nextDouble();

        System.out.println("enter the capacitor value: ");
        double C = sc.nextDouble();
        
        if(R1<=0 || R2<=0 || C<=0){
            System.out.println("An error ouccured Due to invalid values! please Enter the valid value");
            sc.close();
            return;
        }
        double frequency = 1.44/((R1+2*R2)*C);
        double DutyCycle = ((R1+R2)/(R1+2*R2))*100;

        System.out.println("\n---Results---");
        System.out.printf("The Frequency is %.4f Hz\n", frequency);
        System.out.printf("The DutyCycle is %.2f%% \n",DutyCycle);
        sc.close();
    }
    
}