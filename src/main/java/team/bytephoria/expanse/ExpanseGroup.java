package team.bytephoria.expanse;

import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import team.bytephoria.expanse.builder.group.ExpanseGroupBuilder;
import team.bytephoria.expanse.builder.group.SimpleExpanseGroupBuilder;

import java.util.List;
import java.util.Map;

/**
 * Aggregates multiple {@link Expanse} instances under different namespaces and
 * coordinates resolution of both prefixed and unprefixed placeholders.
 * <p>
 * Example:
 * <pre>
 * {player.name}  → resolved using "player" expanse
 * {server.motd}  → resolved using "server" expanse
 * {name}         → resolved using any matching type or global expanse
 * </pre>
 */
public interface ExpanseGroup extends PlaceholderResolver<Object> {

    /**
     * Returns the mapping of registered namespaces to their associated {@link Expanse} instances.
     * <p>
     * Used to resolve tokens with a namespace prefix (e.g. <code>{player.name}</code>).
     *
     * @return an immutable map of prefix-to-expanse associations
     */
    Map<String, Expanse<?>> prefixed();

    /**
     * Returns a list of global expanses that are evaluated when:
     * <ul>
     *     <li>a token has no namespace prefix (e.g. <code>{name}</code>), or</li>
     *     <li>no prefixed expanse can resolve the token.</li>
     * </ul>
     *
     * @return an immutable list of global expanses
     */
    List<Expanse<?>> globals();

    /**
     * Creates a new {@link ExpanseGroupBuilder} instance.
     *
     * @return a fresh builder for constructing {@link ExpanseGroup} instances
     */
    @Contract(" -> new")
    static @NotNull ExpanseGroupBuilder create() {
        return new SimpleExpanseGroupBuilder();
    }
}
