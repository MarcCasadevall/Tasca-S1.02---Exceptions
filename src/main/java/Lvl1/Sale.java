package Lvl1;
import java.util.ArrayList;

public class Sale {

    private final ArrayList<Product> products = new ArrayList<>();
    private double totalPrice;

    public Sale() {
        this.totalPrice = 0;
    }

    public ArrayList<Product> getProducts() {
        return products;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public double calculateTotal() throws EmptySaleException {
        if (products.isEmpty() ){
            throw new EmptySaleException();
        }

        this.totalPrice = 0;

        for (Product product : products) {

            this.totalPrice += product.getPrice();
        }

        return this.totalPrice;
    }
}
