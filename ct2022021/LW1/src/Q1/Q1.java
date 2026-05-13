import java.util.Scanner;

public class Q1 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int a,b,c;
        System.out.println("Enter the first number");
        a = input.nextInt();
        System.out.println("enter the second number");
        b = input.nextInt();
        System.out.println("enter the third number");
        c = input.nextInt();

        int small =a;
        if(a>b){
            small=b;

        }else if(a>c){
            small=c;
        }
        System.out.println("smallest number is : " +small);
    }
}