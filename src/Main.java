import java.util.Scanner;

public class Main {

    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        System.out.print("Price: ");
        double price = scanner.nextDouble();

        System.out.print("Taxes: ");
        double taxes = scanner.nextDouble();

        double taxRate = taxes / 100 ;

        double finalPrice = Math.ceil(price + (price * taxRate)) ;

        System.out.println("You're dead, your total is: " + finalPrice + " Sorry Partner, Death and Taxes");


        scanner.close();



    }

}
