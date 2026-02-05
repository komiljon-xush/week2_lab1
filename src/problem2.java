public class problem2 {
    public static void main(String[] args){

        double radius=Math.random();
        int irand= (int)(Math.random()*(10-0+1)+0);
        System.out.print(irand);
    double circumference=2*Math.PI*irand;
   double area=Math.PI*irand*irand;
   System.out.printf("%f %n %f"  ,circumference,area);
    }
}
