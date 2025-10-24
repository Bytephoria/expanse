package team.bytephoria.expanse.resolver;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import team.bytephoria.expanse.util.ExpanseTokens;

/**
 * Base utility class for parsing placeholder-containing text efficiently.
 * <p>
 * This parser performs a single-pass character-based scan, avoiding regex,
 * and delegates actual token resolution to {@link #resolveToken(String)}.
 * <p>
 * Subclasses define how tokens are interpreted and replaced.
 */
public abstract class AbstractPatternParser {

    /**
     * Parses the given text and replaces all tokens between
     * {@link ExpanseTokens#OPEN} and {@link ExpanseTokens#CLOSE}.
     * <p>
     * Each detected token is passed to {@link #resolveToken(String)} for evaluation.
     *
     * @param text the raw input text
     * @return the parsed and resolved text
     */
    public @NotNull String parse(final @NotNull String text) {
        if (text.isEmpty()) {
            return text;
        }

        final char[] chars = text.toCharArray();
        final int length = chars.length;
        final StringBuilder stringBuilder = new StringBuilder(length);

        int index = 0;
        while (index < length) {
            final char c = chars[index];

            if (c == ExpanseTokens.OPEN) {
                final int start = index + 1;
                int end = -1;

                for (int j = start; j < length; j++) {
                    if (chars[j] == ExpanseTokens.CLOSE) {
                        end = j;
                        break;
                    }

                    if (chars[j] == ExpanseTokens.OPEN) {
                        break;
                    }
                }

                if (end != -1) {
                    final String token = text.substring(start, end);
                    final String replacement = this.resolveToken(token);

                    stringBuilder.append(replacement != null
                            ? replacement
                            : ExpanseTokens.OPEN + token + ExpanseTokens.CLOSE);

                    index = end + 1;
                    continue;
                }
            }

            stringBuilder.append(c);
            index++;
        }

        return stringBuilder.toString();
    }

    /**
     * Resolves a single token detected within the text.
     *
     * @param token the token text (e.g. {@code player.name} or {@code ping})
     * @return the replacement string, or {@code null} if unresolved
     */
    protected abstract @Nullable String resolveToken(final @NotNull String token);
}
