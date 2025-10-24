package team.bytephoria.expanse.builder.group;

import org.jetbrains.annotations.NotNull;
import team.bytephoria.expanse.Expanse;
import team.bytephoria.expanse.ExpanseGroup;

/**
 * Fluent builder for constructing {@link ExpanseGroup} instances.
 * <p>
 * Provides a declarative API to register both prefixed and global {@link Expanse}s
 * before building an immutable {@link ExpanseGroup}.
 *
 * <p>Example:
 * <pre>{@code
 * ExpanseGroup group = ExpanseGroup.create()
 *     .register("player", playerExpanse)
 *     .register("server", serverExpanse)
 *     .registerGlobal(globalExpanse)
 *     .build();
 * }</pre>
 */
public interface ExpanseGroupBuilder {

    /**
     * Registers an {@link Expanse} using its type name (in lowercase)
     * as the prefix key (e.g. {@code Player.class -> "player"}).
     *
     * @param expanse the expanse to register
     * @return this builder instance
     */
    ExpanseGroupBuilder register(final @NotNull Expanse<?> expanse);

    /**
     * Registers a prefixed {@link Expanse}, used for tokens such as
     * <code>{prefix.key}</code>.
     *
     * @param prefix  the namespace prefix (e.g. "player")
     * @param expanse the expanse to register under this prefix
     * @return this builder instance
     */
    ExpanseGroupBuilder register(final @NotNull String prefix, final @NotNull Expanse<?> expanse);

    /**
     * Registers a global (unprefixed) {@link Expanse}, whose placeholders
     * can be accessed directly as <code>{key}</code>.
     *
     * @param expanse the global expanse to register
     * @return this builder instance
     */
    ExpanseGroupBuilder registerGlobal(final @NotNull Expanse<?> expanse);

    /**
     * Builds and returns an immutable {@link ExpanseGroup} containing
     * all registered expanses.
     *
     * @return the constructed expanse group
     */
    ExpanseGroup build();
}
