import java.util.Scanner;


public class problem3 {
    public static void main(String[]args){
        Scanner input= new Scanner(System.in);
        System.out.print("Enter your grade: ");
        int num=input.nextInt();
         if (num<60)
             System.out.print("F");
         else if (num>=60 && num<70)
             System.out.print("D");
         else if (num>=70 && num<80)
             System.out.print("C");
         else if (num>=80 && num<90)
             System.out.print("B");
         else if (num>=90 && num<100)
             System.out.print("A");
    }
}
