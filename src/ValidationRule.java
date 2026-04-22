import java.util.function.Function;
import java.util.function.Predicate;

// Un predicat qui detecte le probleme + une fonction qui fabrique
// l'exception adequate. Generique pour reutiliser dans plusieurs VO.
public record ValidationRule<T>(
    Predicate<T> failsWhen,
    Function<T, RuntimeException> onFail
) {
    public void check(T target) {
        if (failsWhen.test(target)) {
            throw onFail.apply(target);
        }
    }
}
