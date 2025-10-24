package team.bytephoria.expanse.resolver;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import team.bytephoria.expanse.PlaceholderFunction;
import team.bytephoria.expanse.Expanse;

import java.util.Map;

/**
 * Resolves placeholders for a single {@link Expanse} instance.
 * <p>
 * This class extends {@link AbstractPatternParser} to efficiently scan text and
 * replace tokens using a local map of registered {@link PlaceholderFunction}s.
 *
 * @param <T> the context type handled by this resolver
 */
public final class SimplePatternResolver<T> extends AbstractPatternParser {

    private final Map<String, PlaceholderFunction<T>> placeholders;
    private final T context;

    /**
     * Creates a new resolver for the given placeholder map and context.
     *
     * @param placeholders the map of placeholder keys to their associated functions
     * @param context      the context instance used during resolution
     */
    public SimplePatternResolver(final @NotNull Map<String, PlaceholderFunction<T>> placeholders, T context) {
        this.placeholders = placeholders;
        this.context = context;
    }

    /**
     * Resolves a single token using the local placeholder map.
     *
     * @param token the token key (without braces)
     * @return the resolved value, or {@code null} if not found
     */
    @Override
    protected @Nullable String resolveToken(final @NotNull String token) {
        final PlaceholderFunction<T> placeholderFunction = this.placeholders.get(token);
        return placeholderFunction != null ? placeholderFunction.apply(this.context) : null;
    }
}
