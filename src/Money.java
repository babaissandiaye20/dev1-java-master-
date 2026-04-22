import java.math.BigDecimal;
import java.util.List;
import java.util.Set;

public record Money(BigDecimal amount, String currency) {

    // Seules devises acceptees par le cahier des charges.
    private static final Set<String> ALLOWED_CURRENCIES = Set.of("FCFA", "EUR");

    // On regroupe amount et currency pour qu'une seule ValidationRule les voie.
    private record Input(BigDecimal amount, String currency) {}

    private static final List<ValidationRule<Input>> RULES = List.of(
        new ValidationRule<>(
            in -> in.amount() == null,
            in -> new IllegalArgumentException("amount is required")),
        new ValidationRule<>(
            in -> in.amount().signum() < 0,
            in -> new IllegalArgumentException("amount cannot be negative")),
        new ValidationRule<>(
            in -> in.currency() == null,
            in -> new IllegalArgumentException("currency is required")),
        new ValidationRule<>(
            in -> !ALLOWED_CURRENCIES.contains(in.currency()),
            in -> new InvalidCurrencyException("currency not supported: " + in.currency()))
    );

    public Money {
        Input in = new Input(amount, currency);
        for (var rule : RULES) rule.check(in);
    }

    // Retourne toujours un nouveau Money, jamais de mutation.
    public Money add(Money other) {
        if (other == null) {
            throw new IllegalArgumentException("other is required");
        }
        if (!currency.equals(other.currency)) {
            throw new InvalidCurrencyException(
                "cannot add " + other.currency + " to " + currency);
        }
        return new Money(amount.add(other.amount), currency);
    }
}
