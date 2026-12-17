package org.example.block;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class QuoteTest {

    @Test
    void shouldCreateQuote() {
        Quote quote = new Quote("Hello");

        assertEquals("Hello", quote.getContent());
        assertEquals("> Hello", quote.toString());
    }

    @Test
    void shouldFormatMultilineQuote() {
        Quote quote = new Quote("First line\nSecond line\nThird line");

        assertEquals(
                "> First line\n> Second line\n> Third line",
                quote.toString()
        );
    }

    @Test
    void shouldSupportEmptyContent() {
        Quote quote = new Quote("");

        assertEquals("", quote.getContent());
        assertEquals("> ", quote.toString());
    }

    @Test
    void shouldThrowExceptionWhenContentIsNull() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Quote(null)
        );
    }

    @Test
    void shouldBeEqualWhenContentsAreTheSame() {
        Quote first = new Quote("Hello");
        Quote second = new Quote("Hello");

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void shouldNotBeEqualWhenContentsAreDifferent() {
        Quote first = new Quote("Hello");
        Quote second = new Quote("World");

        assertNotEquals(first, second);
    }

    @Test
    void shouldBeEqualToItself() {
        Quote quote = new Quote("Hello");

        assertEquals(quote, quote);
    }

    @Test
    void shouldNotBeEqualToNullOrAnotherType() {
        Quote quote = new Quote("Hello");

        assertNotEquals(null, quote);
        assertNotEquals("Hello", quote);
    }
}
