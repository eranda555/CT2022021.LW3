package Q5;
import java.util.Scanner;
public class Q5 {
    public static void main(String[] args) {
        Scanner Scanner = new Scanner(System.in);
        System.out.println("slect the menu category");
        System.out.println("1. entree");
        System.out.println("2. side dish");
        System.out.println("3. drink");

        int Selection = Scanner.nextInt();
        switch (Selection){
            case 0:
                System.out.println("1. entree");
                System.out.println("Tofu Burger $3.49");
                System.out.println("Cajun Chicken $4.59");
                System.out.println("Buffalo Wings $3.99");
                System.out.println("Rainbow Fillet $2.99");

                break;
            case 1:
                System.out.println("2. side dish");
                System.out.println("Rice Cracker $0.79");
                System.out.println("No-Salt Fries $0.69");
                System.out.println("Zucchini $1.09 ");
                System.out.println("Brown Rice $0.59");
                break;
            case 2:
                System.out.println("3. drink");
                System.out.println("Cafe Mocha $1.99");
                System.out.println("Cafe Latte $1.90");
                System.out.println("Espresso $2.49");
                System.out.println("Oolong Tea $0.99");
                break;
            default:
                System.out.println("invalid menu");

        }
        System.out.println("enter the menu number : ");
        int food = Scanner.nextInt();

        switch (food){
            case 1:
                System.out.println("you ordered Tofu Burger $3.49 ");
                break;
            case 2:
                System.out.println("you ordered Cajun Chicken $4.59");
                break;
            case 3:
                System.out.println("you ordered Buffalo Wings $3.99");
                break;
            case 4:
                System.out.println("you ordered Rainbow Fillet $2.99");
                break;
            case 5:
                System.out.println("you ordered Rice Cracker $0.79");
                break;
            case 6:
                System.out.println("you ordered No-Salt Fries $0.69");
                break;
            case 7:
                System.out.println("you ordered Zucchini $1.09");
                break;
            case 8:
                System.out.println("you ordered Brown Rice $0.5");
                break;
            case 9:
                System.out.println("you ordered  Cafe Mocha $1.99");
                break;
            case 10:
                System.out.println("you ordered Cafe Latte $1.90");
                break;
            case 11:
                System.out.println("you ordered Espresso $2.49");
                break;
            case 12:
                System.out.println("you ordered Oolong Tea $0.99");
                break;

        }
        }
    }

