import java.util.List;

public record SKU(String value) {

    // 3 lettres majuscules, un tiret, 4 a 6 chiffres.
    private static final String REGEX = "^[A-Z]{3}-[0-9]{4,6}$";

    private static final List<ValidationRule<String>> RULES = List.of(
        new ValidationRule<>(
            v -> v == null,
            v -> new IllegalArgumentException("SKU is required")),
        new ValidationRule<>(
            v -> !v.matches(REGEX),
            v -> new IllegalArgumentException("invalid SKU format: " + v))
    );

    public SKU {
        for (var rule : RULES) rule.check(value);
    }
}
