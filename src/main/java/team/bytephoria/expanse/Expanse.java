package team.bytephoria.expanse;

import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import team.bytephoria.expanse.builder.expanse.ExpanseBuilder;
import team.bytephoria.expanse.builder.expanse.SimpleExpanseBuilder;
import team.bytephoria.expanse.resolver.SimplePatternResolver;

import java.util.Map;

/**
 * Represents a registry of placeholders bound to a specific context type {@code T}.
 * <p>
 * Each {@link Expanse} defines how to resolve unprefixed tokens such as
 * <code>{name}</code> or <code>{ping}</code> using an instance of {@code T}.
 *
 * @param <T> the context type for this expanse
 */
public interface Expanse<T> extends PlaceholderResolver<Object> {

    /**
     * Creates a new {@link ExpanseBuilder} for the given context type.
     *
     * @param type the context class
     * @param <T>  the context type parameter
     * @return a new expanse builder
     */
    @Contract("_ -> new")
    static <T> @NotNull ExpanseBuilder<T> of(final @NotNull Class<T> type) {
        return new SimpleExpanseBuilder<>(type);
    }

    /**
     * Returns the context type handled by this expanse.
     *
     * @return the associated context class
     */
    Class<T> type();

    /**
     * Returns an immutable mapping of placeholder keys to their associated functions.
     *
     * @return an immutable map of registered placeholder functions
     */
    Map<String, PlaceholderFunction<T>> placeholders();

    /**
     * Resolves all placeholders within the specified text using the given typed context.
     *
     * @param text     the input text containing tokens
     * @param context  the context instance used for resolution
     * @return the resolved text
     */
    default String resolve(final @NotNull String text, final @NotNull T context) {
        return this.resolve(text, (Object) context);
    }

    /**
     * Resolves placeholders using one or more context objects.
     * <p>
     * Only contexts that are instances of {@link #type()} are used;
     * all others are ignored.
     *
     * @param text      the input text (may contain tokens)
     * @param contexts  one or more potential context instances
     * @return the resolved text
     */
    @Override
    default String resolve(final @Nullable String text, final @Nullable Object @Nullable ... contexts) {
        if (text == null || text.isEmpty()) {
            return text;
        }

        T match = null;
        if (contexts != null) {
            for (final Object context : contexts) {
                if (context != null && this.type().isInstance(context)) {
                    match = this.type().cast(context);
                    break;
                }
            }
        }

        return new SimplePatternResolver<>(this.placeholders(), match).parse(text);
    }
}
