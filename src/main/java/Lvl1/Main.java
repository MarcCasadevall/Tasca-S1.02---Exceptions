package Lvl1;

public class Main {
    public static void main(String[] args) {

        Sale sale = new Sale();


        try {
            Product a = sale.getProducts().get(4);
            System.out.println("El producto " + a.getName());

        } catch (IndexOutOfBoundsException b) {
            System.out.println("Error " + b.getMessage());
        }

        System.out.println("El programa sigue funcionando porque capturo la Exception");

        System.out.println(sale.calculateTotal());

        System.out.println("Esta linea no se va a ejecutar porque es RuntimeException");
    }
}
