package team.bytephoria.expanse;

/**
 * Resolves placeholders contained within a text using one or more context objects.
 * <p>
 * Implementations typically scan for tokens such as <code>{key}</code> or
 * <code>{namespace.key}</code> and replace them with their evaluated values.
 *
 * @param <C> the context type used during placeholder resolution
 */
public interface PlaceholderResolver<C> {

    /**
     * Resolves all placeholders within the given {@code text}, using one or more context objects.
     * <p>
     * Implementations must be null-safe and return the input text unchanged
     * when no placeholders are resolved.
     *
     * @param text      the input text (may contain tokens like <code>{key}</code> or <code>{prefix.key}</code>)
     * @param contexts  one or more context objects used to evaluate placeholder values
     * @return the resolved text, or the original input if no resolution occurred
     */
    String resolve(String text, C... contexts);
}
