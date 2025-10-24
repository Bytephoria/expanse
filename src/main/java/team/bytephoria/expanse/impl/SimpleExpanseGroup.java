package team.bytephoria.expanse.impl;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import team.bytephoria.expanse.Expanse;
import team.bytephoria.expanse.ExpanseGroup;
import team.bytephoria.expanse.PlaceholderFunction;
import team.bytephoria.expanse.resolver.AbstractPatternParser;
import team.bytephoria.expanse.util.ExpanseTokens;

import java.util.*;

/**
 * High-performance implementation of {@link ExpanseGroup}.
 * <p>
 * Resolves placeholders such as {@code {key}} and {@code {namespace.key}} in a
 * single pass, delegating scanning to {@link AbstractPatternParser}.
 * <p>
 * Uses contextual type matching and supports both global and namespaced expanses.
 */
public final class SimpleExpanseGroup implements ExpanseGroup {

    private final Map<String, Expanse<?>> prefixed;
    private final List<Expanse<?>> globals;

    private Map<Class<?>, Object> contextIndex = Collections.emptyMap();
    private final AbstractPatternParser parser;

    /**
     * Creates a new group with the specified prefixed and global expanses.
     *
     * @param prefixed the prefix-to-expanse mapping (e.g. "player" → PlayerExanse)
     * @param globals  the list of global expanses (unprefixed)
     */
    public SimpleExpanseGroup(
            final @NotNull Map<String, Expanse<?>> prefixed,
            final @NotNull List<Expanse<?>> globals
    ) {
        this.prefixed = Map.copyOf(prefixed);
        this.globals = List.copyOf(globals);

        // Anonymous parser for inlined token resolution
        this.parser = new AbstractPatternParser() {
            @Override
            protected @Nullable String resolveToken(final @NotNull String token) {
                return SimpleExpanseGroup.this.resolveTokenInternal(token);
            }
        };
    }

    @Override
    public @NotNull Map<String, Expanse<?>> prefixed() {
        return this.prefixed;
    }

    @Override
    public @NotNull List<Expanse<?>> globals() {
        return this.globals;
    }

    @Override
    public @Nullable String resolve(final @Nullable String text, final @Nullable Object @Nullable... contexts) {
        if (text == null || text.isEmpty()) {
            return text;
        }

        this.contextIndex = this.buildContextIndex(contexts);
        return this.parser.parse(text);
    }

    // Internal resolution logic

    private @Nullable String resolveTokenInternal(final @NotNull String token) {
        final int dot = token.indexOf(ExpanseTokens.DOT);
        if (dot > 0) {
            final String prefix = token.substring(0, dot);
            final String key = token.substring(dot + 1);
            final Expanse<?> expanse = this.prefixed.get(prefix);
            if (expanse == null) {
                return null;
            }

            return this.resolveFromExpanse(expanse, key);
        }

        // Try type-matched contexts
        for (final Object context : this.contextIndex.values()) {
            final String result = this.resolveFromTypeCompatibleExpanses(token, context);
            if (result != null) {
                return result;
            }
        }

        // Fallback: global expanses
        for (final Expanse<?> global : this.globals) {
            final String result = this.resolveFromExpanse(global, token);
            if (result != null) {
                return result;
            }
        }

        return null;
    }

    private @NotNull Map<Class<?>, Object> buildContextIndex(final @Nullable Object @Nullable... contexts) {
        final Map<Class<?>, Object> map = new LinkedHashMap<>();
        if (contexts != null) {
            for (final Object context : contexts) {
                if (context != null) {
                    map.putIfAbsent(context.getClass(), context);
                }
            }
        }
        return map;
    }

    private @Nullable String resolveFromExpanse(final @NotNull Expanse<?> expanse, final String key) {
        final PlaceholderFunction<?> placeholderFunction = expanse.placeholders().get(key);
        if (placeholderFunction == null) {
            return null;
        }

        final Object context = this.findContextForType(expanse.type());
        return applyPlaceholder(placeholderFunction, context, expanse.type());
    }

    private @Nullable String resolveFromTypeCompatibleExpanses(final String key, final Object ctx) {
        for (final Expanse<?> expanse : this.prefixed.values()) {
            final String result = this.resolveWithContextIfMatches(expanse, key, ctx);
            if (result != null) return result;
        }

        for (final Expanse<?> global : this.globals) {
            final String result = this.resolveWithContextIfMatches(global, key, ctx);
            if (result != null) return result;
        }

        return null;
    }

    @SuppressWarnings("unchecked")
    private @Nullable String resolveWithContextIfMatches(
            final Expanse<?> expanse,
            final String key,
            final Object context
    ) {
        if (context == null || !expanse.type().isAssignableFrom(context.getClass())) {
            return null;
        }

        final PlaceholderFunction<Object> placeholderFunction =
                (PlaceholderFunction<Object>) expanse.placeholders().get(key);
        return placeholderFunction != null ? placeholderFunction.apply(context) : null;
    }

    private @Nullable Object findContextForType(final @NotNull Class<?> type) {
        if (type == Void.class) return null;

        final Object exact = this.contextIndex.get(type);
        if (exact != null) return exact;

        for (final Map.Entry<Class<?>, Object> entry : this.contextIndex.entrySet()) {
            if (type.isAssignableFrom(entry.getKey())) {
                return entry.getValue();
            }
        }

        return null;
    }

    @SuppressWarnings("unchecked")
    private static <T> @Nullable String applyPlaceholder(
            final PlaceholderFunction<?> placeholderFunction,
            final Object context,
            final Class<T> type
    ) {
        final PlaceholderFunction<T> cast = (PlaceholderFunction<T>) placeholderFunction;
        if (type == Void.class) return cast.apply(null);
        if (context == null) return null;
        return cast.apply(type.cast(context));
    }
}
