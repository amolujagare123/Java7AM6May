package loops;

import java.util.Scanner;

public class SwitchCaseWithDoWhile {

    public static void main(String[] args) {


        int a = 100;
        int b = 10;
        int c;
        String operation= "";
        String choice = "";
        Scanner sc = new Scanner(System.in);


        do {

            System.out.println("Enter a = ");
            a = sc.nextInt();

            System.out.println("Enter b = ");
            b = sc.nextInt();

            System.out.println("Enter operation = ");
            operation = sc.next();

            switch (operation) {

                case "add":
                    c = a + b;
                    System.out.println("Addition=" + c);
                    break;
                case "sub":
                    c = a - b;
                    System.out.println("subtraction=" + c);
                    break;
                case "mult":
                    c = a * b;
                    System.out.println("subtraction=" + c);
                    break;
                case "div":
                    c = a / b;
                    System.out.println("Division=" + c);
                    break;
            }

            System.out.println("Do you want to continue (Y/N)? :");
            choice = sc.next();
        } while (choice.equalsIgnoreCase("y"));
    }
}
