package team.bytephoria.expanse;

/**
 * Represents a function that produces a placeholder value based on a given context.
 * <p>
 * Typically registered within an {@link Expanse} to define how a specific key
 * (e.g. <code>{name}</code> or <code>{ping}</code>) is computed.
 *
 * @param <T> the context type from which values are extracted
 */
@FunctionalInterface
public interface PlaceholderFunction<T> {

    /**
     * Applies this function to the given context to compute a placeholder value.
     *
     * @param context the context object (may be {@code null} for static placeholders)
     * @return the resolved string value, or {@code null} if none
     */
    String apply(T context);
}
