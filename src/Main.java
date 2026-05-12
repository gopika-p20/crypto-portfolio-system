import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter crypto name: ");
        String name = sc.nextLine();

        System.out.print("Enter price: ");
        double price = sc.nextDouble();

        System.out.print("Enter quantity: ");
        double quantity = sc.nextDouble();

        Crypto crypto = new Crypto(name, price, quantity);

        crypto.display();

        System.out.println("Total Value : $" + crypto.getValue());

        sc.close();
    }
}