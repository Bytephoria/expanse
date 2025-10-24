package team.bytephoria.expanse.builder.expanse;

import org.jetbrains.annotations.NotNull;
import team.bytephoria.expanse.Expanse;

import java.util.function.Function;

/**
 * Fluent builder for constructing {@link Expanse} instances.
 * <p>
 * Provides a concise API to register placeholder keys mapped to
 * {@link Function} resolvers, then produce an immutable {@link Expanse}.
 *
 * <p>Example:
 * <pre>{@code
 * Expanse<Player> expanse = Expanse.of(Player.class)
 *     .register("name", Player::getName)
 *     .register("ping", p -> p.getPing() + "ms")
 *     .build();
 * }</pre>
 *
 * @param <T> the context type handled by the expanse
 */
public interface ExpanseBuilder<T> {

    /**
     * Registers a placeholder key and its corresponding resolver function.
     *
     * @param key      the placeholder key (e.g. "name")
     * @param resolver a function that computes the placeholder's value from the context
     * @return this builder instance
     */
    ExpanseBuilder<T> register(final @NotNull String key, final @NotNull Function<T, String> resolver);

    /**
     * Builds and returns an immutable {@link Expanse}.
     *
     * @return the constructed expanse instance
     */
    Expanse<T> build();
}
