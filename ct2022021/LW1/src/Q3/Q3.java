import java.util.Scanner;

public class Q3 {
    public static void main(String[] args){
        Scanner Scanner = new Scanner(System.in);
        System.out.println("enter the power of 10 : ");
        int power = Scanner.nextInt();
        switch (power) {
            case 0:
                System.out.println("Million");
                break;
            case 1:
                System.out.println("Billion");
                break;
            case 2:
                System.out.println("Trillion");
                break;
            case 3:
                System.out.println("Quadrillion");
                break;
            case 4:
                System.out.println("Quintillion");
                break;
            case 5:
                System.out.println("Sextillion");
                break;
            case 6:
                System.out.println("Nonillion");
                break;
            case 7:
                System.out.println("Googol");
                break;
            default:
                System.out.println("to much");
        }
    }
}