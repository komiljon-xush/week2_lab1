import java.util.Scanner;

public class problem8 {
    public static void main(String[]args){
        Scanner input= new Scanner(System.in);
        int num=input.nextInt();
        while(num/10>0 ){
            num=num%10;
            int newnum=num;
            num=num/10;


        System.out.print(newnum);}
    }
}
