import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) {

        // Cas nominal : doit passer sans exception.
        SKU sku = new SKU("TEC-999999");
        Money price = new Money(new BigDecimal("1000"), "FCFA");
        Product laptop = new Product(sku, "Ordinateur portable", price);
        System.out.println("Produit valide : " + laptop);

        System.out.println("\nTentatives de creer un Product avec des valeurs absurdes :");
        tryFail("SKU null",  () -> new Product(null, "Nom", price));
        tryFail("Nom vide",  () -> new Product(sku,  "   ", price));
        tryFail("Nom null",  () -> new Product(sku,  null,  price));
        tryFail("Prix null", () -> new Product(sku,  "Nom", null));

        System.out.println("\nTentatives d'abuser applyDiscount :");
        tryFail("Discount 0",    () -> laptop.applyDiscount(BigDecimal.ZERO));
        tryFail("Discount 150",  () -> laptop.applyDiscount(new BigDecimal("150")));
        tryFail("Discount null", () -> laptop.applyDiscount(null));
    }

    private static void tryFail(String label, Runnable action) {
        try {
            action.run();
            System.out.println("[FAIL] " + label + " - aucune exception !");
        } catch (RuntimeException e) {
            System.out.println("[OK]   " + label + " -> " + e.getMessage());
        }
    }
}
