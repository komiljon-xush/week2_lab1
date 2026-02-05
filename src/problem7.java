import java.util.Scanner;

public class problem7 {
    public static void main(String[] args){
        Scanner input= new Scanner(System.in);
        int num= input.nextInt();
        int count=1;
        while(num/10>0){
            count++;

         num/=10;
        }

System.out.print(count);
    }
}
