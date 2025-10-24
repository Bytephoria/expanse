package team.bytephoria.expanse.builder.group;

import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import team.bytephoria.expanse.Expanse;
import team.bytephoria.expanse.ExpanseGroup;
import team.bytephoria.expanse.impl.SimpleExpanseGroup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Default implementation of {@link ExpanseGroupBuilder}.
 * <p>
 * Collects registered expanses and builds an immutable {@link SimpleExpanseGroup}.
 */
public final class SimpleExpanseGroupBuilder implements ExpanseGroupBuilder {

    private final Map<String, Expanse<?>> prefixed = new HashMap<>();
    private final List<Expanse<?>> globals = new ArrayList<>();

    @Override
    public ExpanseGroupBuilder register(final @NotNull Expanse<?> expanse) {
        final String key = expanse.type().getSimpleName().toLowerCase();
        return this.register(key, expanse);
    }

    @Override
    public ExpanseGroupBuilder register(final @NotNull String prefix, final @NotNull Expanse<?> expanse) {
        if (this.prefixed.containsKey(prefix)) {
            throw new IllegalArgumentException("Duplicate prefix: " + prefix);
        }

        this.prefixed.put(prefix, expanse);
        return this;
    }

    @Override
    public ExpanseGroupBuilder registerGlobal(final @NotNull Expanse<?> expanse) {
        this.globals.add(expanse);
        return this;
    }

    /**
     * Builds a new immutable {@link ExpanseGroup} containing all registered
     * prefixed and global expanses.
     *
     * @return a new immutable group instance
     */
    @Contract(" -> new")
    @Override
    public @NotNull ExpanseGroup build() {
        return new SimpleExpanseGroup(this.prefixed, this.globals);
    }
}
