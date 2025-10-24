package team.bytephoria.expanse.builder.expanse;

import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import team.bytephoria.expanse.Expanse;
import team.bytephoria.expanse.PlaceholderFunction;
import team.bytephoria.expanse.impl.SimpleExpanse;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

/**
 * Default implementation of {@link ExpanseBuilder}.
 * <p>
 * Collects placeholder mappings and constructs a new immutable {@link SimpleExpanse}.
 *
 * @param <T> the context type handled by the expanse
 */
public final class SimpleExpanseBuilder<T> implements ExpanseBuilder<T> {

    private final Map<String, PlaceholderFunction<T>> placeholders = new HashMap<>();
    private final Class<T> type;

    /**
     * Creates a new builder for the given context type.
     *
     * @param type the context class handled by the expanse
     */
    public SimpleExpanseBuilder(final @NotNull Class<T> type) {
        this.type = type;
    }

    @Override
    public ExpanseBuilder<T> register(final @NotNull String key, final @NotNull Function<T, String> resolver) {
        if (this.placeholders.containsKey(key)) {
            throw new IllegalArgumentException("Duplicate placeholder key: " + key);
        }

        this.placeholders.put(key, resolver::apply);
        return this;
    }

    /**
     * Builds a new immutable {@link Expanse} containing all registered placeholders.
     *
     * @return a new immutable expanse instance
     */
    @Contract(" -> new")
    @Override
    public @NotNull Expanse<T> build() {
        return new SimpleExpanse<>(this.type, this.placeholders);
    }
}
