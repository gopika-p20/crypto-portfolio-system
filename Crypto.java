
public class Crypto {

    String name;
    double price;
    double quantity;

    Crypto(String name, double price, double quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    double getValue() {
        return price * quantity;
    }

    void display() {
        System.out.println(name + " : $" + getValue());
    }
}