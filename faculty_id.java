import java.util.*;

class faculty{
    int id;
    String name, phone_no;
    double salary;

    faculty(Scanner sc){
        System.out.printf("enter the faculty id : ");
        id = sc.nextInt();sc.nextLine();
        System.out.printf("enter the faculty name : ");
        name = sc.nextLine();
        System.out.printf("enter the phone no of faculty : ");
        phone_no = sc.nextLine();
        System.out.printf("enter the faculty salary : ");
        salary = sc.nextDouble();
    }
    void display(){
        System.out.printf("faculty id : %d \n faculty Name : %s \n faculty phone no : %s \n faculty salary : %.1f \n ___________________________________",id,name,phone_no,salary);
    }
}
public class faculty_id {
    static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        faculty[] f = new faculty[3];
        for(int i=0;i<3;i++){
        System.out.printf("Enter faculty %d details:\n",i+1);
        f[i] = new faculty(sc);
        System.out.println();
        }
        System.out.println("Faculty details");
        for(int i=0;i<3;i++){
        System.out.println("faculty No-"+(i+1));
        f[i].display();
        }
    }
}   
