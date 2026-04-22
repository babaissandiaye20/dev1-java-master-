import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.UUID;

// Class et pas record parce que applyDiscount doit pouvoir remplacer le prix.
public class Product {

    private final UUID id;
    private final SKU sku;
    private final String name;
    private Money price;

    // Regroupe les 3 parametres du constructeur pour les passer a la regle.
    private record Input(SKU sku, String name, Money price) {}

    private static final List<ValidationRule<Input>> RULES = List.of(
        new ValidationRule<>(
            in -> in.sku() == null,
            in -> new IllegalArgumentException("SKU is required")),
        new ValidationRule<>(
            in -> in.name() == null || in.name().isBlank(),
            in -> new IllegalArgumentException("name is required")),
        new ValidationRule<>(
            in -> in.price() == null,
            in -> new IllegalArgumentException("price is required"))
    );

    public Product(SKU sku, String name, Money price) {
        Input in = new Input(sku, name, price);
        for (var rule : RULES) rule.check(in);

        this.id = UUID.randomUUID();
        this.sku = sku;
        this.name = name;
        this.price = price;
    }

    public UUID getId()     { return id; }
    public SKU getSku()     { return sku; }
    public String getName() { return name; }
    public Money getPrice() { return price; }

    // Deux verifications, if/throw suffit.
    public void applyDiscount(BigDecimal percentage) {
        if (percentage == null) {
            throw new IllegalArgumentException("percentage is required");
        }
        if (percentage.compareTo(new BigDecimal("0.1")) < 0
            || percentage.compareTo(new BigDecimal("100")) > 0) {
            throw new IllegalArgumentException(
                "percentage must be between 0.1 and 100, got: " + percentage);
        }

        // remise = prix * pourcentage / 100, arrondi au centime
        BigDecimal remise = price.amount()
                                 .multiply(percentage)
                                 .divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);

        // Le constructeur de Money revalide les invariants pour nous.
        this.price = new Money(price.amount().subtract(remise), price.currency());
    }

    @Override
    public String toString() {
        return "Product{id=" + id
             + ", sku=" + sku.value()
             + ", name='" + name + '\''
             + ", price=" + price + '}';
    }
}
