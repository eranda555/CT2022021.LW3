import java.util.Scanner;
public class Q2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("0.Magenta");
        System.out.println("1.Cyan");
        System.out.println("2.Red");
        System.out.println("3.Blue");
        System.out.println("4.Green");
        System.out.println("Select one color from the above list:");
        int selection = scanner.nextInt();
        switch (selection) {
            case 0:
                System.out.println("magenta");
                break;
            case 1:
                System.out.println("cyan");
                break;
            case 2:
                System.out.println("red");
                break;
            case 3:
                System.out.println("blue");
                break;
            case 4:
                System.out.println("green");
                break;
            default:
                System.out.println("no clors ");
        }
    }
}