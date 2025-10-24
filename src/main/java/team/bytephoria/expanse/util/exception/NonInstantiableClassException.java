package team.bytephoria.expanse.util.exception;

/**
 * Thrown to indicate that an attempt was made to instantiate a utility class
 * or another class that is not intended to be instantiated.
 * <p>
 * Typically used to enforce non-instantiability in classes that only contain
 * static members, such as utility or constants classes.
 *
 * <p>Example usage:
 * <pre>{@code
 * public final class ExpanseTokens {
 *     private ExpanseTokens() {
 *         throw new NonInstantiableClassException();
 *     }
 * }
 * }</pre>
 */
public final class NonInstantiableClassException extends UnsupportedOperationException {

    /**
     * Constructs a new exception with a default explanatory message.
     */
    public NonInstantiableClassException() {
        super("This class cannot be instantiated.");
    }
}
