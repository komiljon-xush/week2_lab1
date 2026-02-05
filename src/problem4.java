import java.util.Scanner;

public class problem4 {
    public static void main(String[] args){
        Scanner input= new Scanner(System.in);
        int weight=input.nextInt();
        float height= input.nextFloat();
        double BMI=weight/Math.pow(height,2);
        System.out.printf("%f",BMI);





    }
}
