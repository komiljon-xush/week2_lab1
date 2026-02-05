public class boardp2 {
    public static void main(String[] args){
        double second=Math.random();
        int hourand=(int)(Math.random()*(17-9+1)+9);
        int minrand=(int)(Math.random()*(60-0+1)+0);
        System.out.printf("%02d : %02d", hourand, minrand  );
    }
}
