package team.bytephoria.expanse.util;

import team.bytephoria.expanse.util.exception.NonInstantiableClassException;

/**
 * Defines the token delimiters and structural characters used
 * throughout the Expanse parsing and resolution system.
 */
public final class ExpanseTokens {

    private ExpanseTokens() {
        throw new NonInstantiableClassException();
    }

    /** Character that opens a placeholder block ('{'). */
    public static final char OPEN = '{';

    /** Character that closes a placeholder block ('}'). */
    public static final char CLOSE = '}';

    /** Separator used for namespace-qualified placeholders ('.'). */
    public static final char DOT = '.';
}
