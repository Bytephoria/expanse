package team.bytephoria.expanse.impl;

import org.jetbrains.annotations.NotNull;
import team.bytephoria.expanse.Expanse;
import team.bytephoria.expanse.PlaceholderFunction;

import java.util.Map;

/**
 * Immutable implementation of {@link Expanse}.
 * <p>
 * Holds a fixed set of registered placeholders for a given context type.
 *
 * @param <T> the context type for this expanse
 */
public final class SimpleExpanse<T> implements Expanse<T> {

    private final Class<T> type;
    private final Map<String, PlaceholderFunction<T>> placeholders;

    /**
     * Constructs a new immutable expanse for the specified type and placeholder map.
     *
     * @param type         the context class handled by this expanse
     * @param placeholders the immutable mapping of keys to placeholder functions
     */
    public SimpleExpanse(
            final @NotNull Class<T> type,
            final @NotNull Map<String, PlaceholderFunction<T>> placeholders
    ) {
        this.type = type;
        this.placeholders = Map.copyOf(placeholders);
    }

    @Override
    public Class<T> type() {
        return this.type;
    }

    @Override
    public Map<String, PlaceholderFunction<T>> placeholders() {
        return this.placeholders;
    }
}
